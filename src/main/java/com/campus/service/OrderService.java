package com.campus.service;

import com.campus.bean.OrderInfo;
import com.campus.bean.User;
import com.campus.dao.OrderDao;
import com.campus.dao.UserDao;
import com.campus.util.DBManager;

import java.sql.Connection;
import java.sql.SQLException;

public class OrderService {

    private final OrderDao orderDao = new OrderDao();
    private final UserDao userDao = new UserDao();

    public boolean pay(Integer orderId, Integer operatorId) {
        Connection conn = null;
        try {
            conn = DBManager.getConnection();
            conn.setAutoCommit(false);

            OrderInfo order = orderDao.findByTaskId(getTaskIdByOrderId(orderId));
            if (order == null) throw new IllegalStateException("订单不存在");
            if (!order.getPublisherId().equals(operatorId)) throw new IllegalStateException("无权支付");
            if (!"UNPAID".equals(order.getStatus())) throw new IllegalStateException("订单状态异常");

            User payer = userDao.findById(operatorId);
            if (payer.getBalance().compareTo(order.getAmount()) < 0) {
                throw new IllegalStateException("余额不足，请先充值");
            }

            userDao.updateBalance(operatorId, order.getAmount().negate());
            userDao.updateBalance(order.getTakerId(), order.getAmount());
            orderDao.markPaid(order.getId());

            conn.commit();
            return true;
        } catch (Exception e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ignored) {}
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try { conn.setAutoCommit(true); conn.close(); } catch (SQLException ignored) {}
            }
        }
    }

    private Integer getTaskIdByOrderId(Integer orderId) {
        for (OrderInfo o : orderDao.findAll()) {
            if (o.getId().equals(orderId)) return o.getTaskId();
        }
        return null;
    }
}

