package com.campus.servlet;

import com.campus.bean.Review;
import com.campus.bean.Task;
import com.campus.bean.User;
import com.campus.dao.ReviewDao;
import com.campus.dao.TaskDao;
import com.campus.service.ReviewService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/review")
public class ReviewServlet extends HttpServlet {

    private final ReviewDao reviewDao = new ReviewDao();
    private final TaskDao taskDao = new TaskDao();
    private final ReviewService reviewService = new ReviewService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        String action = req.getParameter("action");

        if ("my".equals(action)) {
            if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }
            req.setAttribute("list", reviewDao.findByReviewee(user.getId()));
            req.getRequestDispatcher("/jsp/review-list.jsp").forward(req, resp);
            return;
        }
        if ("submitPage".equals(action)) {
            Integer taskId = Integer.parseInt(req.getParameter("taskId"));
            Task task = taskDao.findById(taskId);
            Review existing = reviewDao.findByTaskId(taskId);
            if (existing != null) {
                session.setAttribute("msg", "该任务已评价过");
                resp.sendRedirect(req.getContextPath() + "/review?action=my");
                return;
            }
            req.setAttribute("task", task);
            req.getRequestDispatcher("/jsp/review-submit.jsp").forward(req, resp);
            return;
        }
        req.setAttribute("list", reviewDao.findAll());
        req.getRequestDispatcher("/jsp/review-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }

        Integer taskId = Integer.parseInt(req.getParameter("taskId"));
        Task task = taskDao.findById(taskId);

        Review review = new Review();
        review.setTaskId(taskId);
        review.setReviewerId(user.getId());
        review.setRevieweeId(task.getTakerId());
        review.setScore(Integer.parseInt(req.getParameter("score")));
        review.setContent(req.getParameter("content"));

        boolean ok = reviewService.submit(review);
        session.setAttribute("msg", ok ? "评价成功！感谢反馈" : "评价失败");
        resp.sendRedirect(req.getContextPath() + "/review?action=my");
    }
}

