package com.campus.service;

import com.campus.bean.OrderInfo;
import com.campus.bean.Task;
import com.campus.bean.User;
import com.campus.dao.OrderDao;
import com.campus.dao.TaskDao;
import com.campus.dao.UserDao;
import com.campus.util.DBManager;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;

public class TaskService {

    private final TaskDao taskDao = new TaskDao();
    private final OrderDao orderDao = new OrderDao();
    private final UserDao userDao = new UserDao();

    public Task publish(Task task) {
        if (task.getPublisherId() == null || task.getReward() == null) {
            throw new IllegalArgumentException("发布者ID和跑腿费必填");
        }
        task.setStatus("PENDING");
        taskDao.insert(task);
        return task;
    }

    public boolean accept(Integer taskId, Integer takerId) {
        Connection conn = null;
        try {
            conn = DBManager.getConnection();
            conn.setAutoCommit(false);

            Task task = taskDao.findById(taskId);
            if (task == null) throw new IllegalStateException("任务不存在");
            if (!"PENDING".equals(task.getStatus())) throw new IllegalStateException("任务当前不可接单");
            if (task.getPublisherId().equals(takerId)) throw new IllegalStateException("不能接自己发布的任务");

            int r = taskDao.updateStatus(taskId, "ACCEPTED", takerId);
            if (r <= 0) throw new IllegalStateException("接单失败");

            OrderInfo order = new OrderInfo();
            order.setTaskId(taskId);
            order.setPublisherId(task.getPublisherId());
            order.setTakerId(takerId);
            order.setAmount(task.getReward());
            order.setStatus("UNPAID");
            orderDao.insert(order);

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

    public boolean finish(Integer taskId) {
        return taskDao.finishTask(taskId) > 0;
    }

    public boolean cancel(Integer taskId, Integer operatorId) {
        Task task = taskDao.findById(taskId);
        if (task == null) return false;
        if (!task.getPublisherId().equals(operatorId)) return false;
        return taskDao.cancelTask(taskId) > 0;
    }
}

