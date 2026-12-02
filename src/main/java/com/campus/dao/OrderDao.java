package com.campus.dao;

import com.campus.bean.OrderInfo;
import com.campus.util.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    public int insert(OrderInfo order) {
        String sql = "INSERT INTO order_info(task_id,publisher_id,taker_id,amount,status) VALUES(?,?,?,?,?)";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, order.getTaskId());
            ps.setInt(2, order.getPublisherId());
            ps.setInt(3, order.getTakerId());
            ps.setBigDecimal(4, order.getAmount());
            ps.setString(5, order.getStatus() == null ? "UNPAID" : order.getStatus());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) order.setId(rs.getInt(1));
                }
            }
            return rows;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public OrderInfo findByTaskId(Integer taskId) {
        String sql = "SELECT o.*, t.title AS task_title, u1.nickname AS publisher_name, u2.nickname AS taker_name " +
                "FROM order_info o LEFT JOIN task t ON o.task_id = t.id " +
                "LEFT JOIN user u1 ON o.publisher_id = u1.id " +
                "LEFT JOIN user u2 ON o.taker_id = u2.id WHERE o.task_id = ?";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, taskId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<OrderInfo> findByPublisher(Integer publisherId) {
        return findBy("publisher_id", publisherId);
    }

    public List<OrderInfo> findByTaker(Integer takerId) {
        return findBy("taker_id", takerId);
    }

    public List<OrderInfo> findAll() {
        String sql = "SELECT o.*, t.title AS task_title, u1.nickname AS publisher_name, u2.nickname AS taker_name " +
                "FROM order_info o LEFT JOIN task t ON o.task_id = t.id " +
                "LEFT JOIN user u1 ON o.publisher_id = u1.id " +
                "LEFT JOIN user u2 ON o.taker_id = u2.id ORDER BY o.create_time DESC";
        return query(sql);
    }

    public int markPaid(Integer id) {
        String sql = "UPDATE order_info SET status = 'PAID', pay_time = NOW() WHERE id = ? AND status = 'UNPAID'";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int refund(Integer id) {
        String sql = "UPDATE order_info SET status = 'REFUNDED' WHERE id = ? AND status = 'PAID'";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private List<OrderInfo> findBy(String column, Integer value) {
        String sql = "SELECT o.*, t.title AS task_title, u1.nickname AS publisher_name, u2.nickname AS taker_name " +
                "FROM order_info o LEFT JOIN task t ON o.task_id = t.id " +
                "LEFT JOIN user u1 ON o.publisher_id = u1.id " +
                "LEFT JOIN user u2 ON o.taker_id = u2.id WHERE o." + column + " = ? ORDER BY o.create_time DESC";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, value);
            return query(sql);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    private List<OrderInfo> query(String sql) {
        List<OrderInfo> list = new ArrayList<>();
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private OrderInfo map(ResultSet rs) throws SQLException {
        OrderInfo o = new OrderInfo();
        o.setId(rs.getInt("id"));
        o.setTaskId(rs.getInt("task_id"));
        o.setPublisherId(rs.getInt("publisher_id"));
        o.setTakerId(rs.getInt("taker_id"));
        o.setAmount(rs.getBigDecimal("amount"));
        o.setStatus(rs.getString("status"));
        Timestamp pt = rs.getTimestamp("pay_time");
        if (pt != null) o.setPayTime(pt.toLocalDateTime());
        Timestamp ct = rs.getTimestamp("create_time");
        if (ct != null) o.setCreateTime(ct.toLocalDateTime());
        o.setTaskTitle(rs.getString("task_title"));
        o.setPublisherName(rs.getString("publisher_name"));
        o.setTakerName(rs.getString("taker_name"));
        return o;
    }
}

