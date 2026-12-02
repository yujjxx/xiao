package com.campus.dao;

import com.campus.bean.Task;
import com.campus.util.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDao {

    public int insert(Task task) {
        String sql = "INSERT INTO task(title,description,task_type,location,reward,publisher_id,status) VALUES(?,?,?,?,?,?,?)";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setString(3, task.getTaskType());
            ps.setString(4, task.getLocation());
            ps.setBigDecimal(5, task.getReward());
            ps.setInt(6, task.getPublisherId());
            ps.setString(7, task.getStatus() == null ? "PENDING" : task.getStatus());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) task.setId(rs.getInt(1));
                }
            }
            return rows;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public Task findById(Integer id) {
        String sql = "SELECT t.*, u1.nickname AS publisher_name, u2.nickname AS taker_name " +
                "FROM task t LEFT JOIN user u1 ON t.publisher_id = u1.id " +
                "LEFT JOIN user u2 ON t.taker_id = u2.id WHERE t.id = ?";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return map(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public List<Task> findAll() {
        return findByStatus(null);
    }

    public List<Task> findByStatus(String status) {
        StringBuilder sql = new StringBuilder(
                "SELECT t.*, u1.nickname AS publisher_name, u2.nickname AS taker_name " +
                "FROM task t LEFT JOIN user u1 ON t.publisher_id = u1.id " +
                "LEFT JOIN user u2 ON t.taker_id = u2.id");
        List<Object> params = new ArrayList<>();
        if (status != null && !status.isEmpty()) {
            sql.append(" WHERE t.status = ?");
            params.add(status);
        }
        sql.append(" ORDER BY t.create_time DESC");
        List<Task> list = new ArrayList<>();
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) ps.setObject(i + 1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Task> findByPublisher(Integer publisherId) {
        String sql = "SELECT t.*, u1.nickname AS publisher_name, u2.nickname AS taker_name " +
                "FROM task t LEFT JOIN user u1 ON t.publisher_id = u1.id " +
                "LEFT JOIN user u2 ON t.taker_id = u2.id WHERE t.publisher_id = ? ORDER BY t.create_time DESC";
        List<Task> list = new ArrayList<>();
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, publisherId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Task> findByTaker(Integer takerId) {
        String sql = "SELECT t.*, u1.nickname AS publisher_name, u2.nickname AS taker_name " +
                "FROM task t LEFT JOIN user u1 ON t.publisher_id = u1.id " +
                "LEFT JOIN user u2 ON t.taker_id = u2.id WHERE t.taker_id = ? ORDER BY t.create_time DESC";
        List<Task> list = new ArrayList<>();
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, takerId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int updateStatus(Integer id, String status, Integer takerId) {
        String sql = "UPDATE task SET status = ?, taker_id = ?, accept_time = NOW() WHERE id = ?";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setObject(2, takerId);
            ps.setInt(3, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int finishTask(Integer id) {
        String sql = "UPDATE task SET status = 'COMPLETED', finish_time = NOW() WHERE id = ?";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public int cancelTask(Integer id) {
        String sql = "UPDATE task SET status = 'CANCELLED' WHERE id = ? AND status = 'PENDING'";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    private Task map(ResultSet rs) throws SQLException {
        Task t = new Task();
        t.setId(rs.getInt("id"));
        t.setTitle(rs.getString("title"));
        t.setDescription(rs.getString("description"));
        t.setTaskType(rs.getString("task_type"));
        t.setLocation(rs.getString("location"));
        t.setReward(rs.getBigDecimal("reward"));
        t.setPublisherId(rs.getInt("publisher_id"));
        t.setStatus(rs.getString("status"));
        Object taker = rs.getObject("taker_id");
        if (taker != null) t.setTakerId(((Number) taker).intValue());
        Timestamp at = rs.getTimestamp("accept_time");
        if (at != null) t.setAcceptTime(at.toLocalDateTime());
        Timestamp ft = rs.getTimestamp("finish_time");
        if (ft != null) t.setFinishTime(ft.toLocalDateTime());
        Timestamp ct = rs.getTimestamp("create_time");
        if (ct != null) t.setCreateTime(ct.toLocalDateTime());
        t.setPublisherName(rs.getString("publisher_name"));
        t.setTakerName(rs.getString("taker_name"));
        return t;
    }
}

