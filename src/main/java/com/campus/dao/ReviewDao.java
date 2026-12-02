package com.campus.dao;

import com.campus.bean.Review;
import com.campus.util.DBManager;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReviewDao {

    public int insert(Review review) {
        String sql = "INSERT INTO review(task_id,reviewer_id,reviewee_id,score,content) VALUES(?,?,?,?,?)";
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, review.getTaskId());
            ps.setInt(2, review.getReviewerId());
            ps.setInt(3, review.getRevieweeId());
            ps.setInt(4, review.getScore());
            ps.setString(5, review.getContent());
            int rows = ps.executeUpdate();
            if (rows > 0) {
                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (rs.next()) review.setId(rs.getInt(1));
                }
            }
            return rows;
        } catch (SQLException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public Review findByTaskId(Integer taskId) {
        String sql = "SELECT r.*, t.title AS task_title, u1.nickname AS reviewer_name, u2.nickname AS reviewee_name " +
                "FROM review r LEFT JOIN task t ON r.task_id = t.id " +
                "LEFT JOIN user u1 ON r.reviewer_id = u1.id " +
                "LEFT JOIN user u2 ON r.reviewee_id = u2.id WHERE r.task_id = ?";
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

    public List<Review> findByReviewee(Integer revieweeId) {
        String sql = "SELECT r.*, t.title AS task_title, u1.nickname AS reviewer_name, u2.nickname AS reviewee_name " +
                "FROM review r LEFT JOIN task t ON r.task_id = t.id " +
                "LEFT JOIN user u1 ON r.reviewer_id = u1.id " +
                "LEFT JOIN user u2 ON r.reviewee_id = u2.id WHERE r.reviewee_id = ? ORDER BY r.create_time DESC";
        List<Review> list = new ArrayList<>();
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, revieweeId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Review> findAll() {
        String sql = "SELECT r.*, t.title AS task_title, u1.nickname AS reviewer_name, u2.nickname AS reviewee_name " +
                "FROM review r LEFT JOIN task t ON r.task_id = t.id " +
                "LEFT JOIN user u1 ON r.reviewer_id = u1.id " +
                "LEFT JOIN user u2 ON r.reviewee_id = u2.id ORDER BY r.create_time DESC";
        List<Review> list = new ArrayList<>();
        try (Connection conn = DBManager.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(map(rs));
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private Review map(ResultSet rs) throws SQLException {
        Review r = new Review();
        r.setId(rs.getInt("id"));
        r.setTaskId(rs.getInt("task_id"));
        r.setReviewerId(rs.getInt("reviewer_id"));
        r.setRevieweeId(rs.getInt("reviewee_id"));
        r.setScore(rs.getInt("score"));
        r.setContent(rs.getString("content"));
        Timestamp ct = rs.getTimestamp("create_time");
        if (ct != null) r.setCreateTime(ct.toLocalDateTime());
        r.setTaskTitle(rs.getString("task_title"));
        r.setReviewerName(rs.getString("reviewer_name"));
        r.setRevieweeName(rs.getString("reviewee_name"));
        return r;
    }
}

