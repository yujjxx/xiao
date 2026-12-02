package com.campus.servlet;

import com.campus.bean.Task;
import com.campus.bean.User;
import com.campus.dao.OrderDao;
import com.campus.dao.TaskDao;
import com.campus.service.TaskService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;
import java.math.BigDecimal;

@WebServlet("/task")
public class TaskServlet extends HttpServlet {

    private final TaskService taskService = new TaskService();
    private final TaskDao taskDao = new TaskDao();
    private final OrderDao orderDao = new OrderDao();

    /** 发布页把地点写在描述里，这里从描述中推断一个简短地点用于列表展示 */
    private String guessLocation(String desc) {
        if (desc == null) return "校内";
        if (desc.contains("食堂")) return "食堂";
        if (desc.contains("驿站") || desc.contains("快递")) return "菜鸟驿站";
        if (desc.contains("图书馆")) return "图书馆";
        if (desc.contains("宿舍")) return "宿舍楼";
        return "校内";
    }

    /** 为“我的订单”页准备任务列表与各状态数量 */
    private void setMyTaskAttrs(HttpServletRequest req, java.util.List<Task> list, String tab) {
        int pending = 0, accepted = 0, completed = 0;
        for (Task t : list) {
            String s = t.getStatus();
            if ("PENDING".equals(s)) pending++;
            else if ("ACCEPTED".equals(s)) accepted++;
            else if ("COMPLETED".equals(s)) completed++;
        }
        req.setAttribute("list", list);
        req.setAttribute("tab", tab);
        req.setAttribute("pendingCount", pending);
        req.setAttribute("acceptedCount", accepted);
        req.setAttribute("completedCount", completed);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");

        if ("list".equals(action) || action == null) {
            String status = req.getParameter("status");
            req.setAttribute("list", taskDao.findByStatus(status));
            req.setAttribute("status", status);
            req.getRequestDispatcher("/jsp/task-list.jsp").forward(req, resp);
            return;
        }
        if ("myPublished".equals(action)) {
            if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }
            setMyTaskAttrs(req, taskDao.findByPublisher(user.getId()), "published");
            req.getRequestDispatcher("/jsp/my-task.jsp").forward(req, resp);
            return;
        }
        if ("myAccepted".equals(action)) {
            if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }
            setMyTaskAttrs(req, taskDao.findByTaker(user.getId()), "accepted");
            req.getRequestDispatcher("/jsp/my-task.jsp").forward(req, resp);
            return;
        }
        if ("publishPage".equals(action)) {
            if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }
            req.getRequestDispatcher("/jsp/task-publish.jsp").forward(req, resp);
            return;
        }
        if ("detail".equals(action)) {
            Integer id = Integer.parseInt(req.getParameter("id"));
            req.setAttribute("task", taskDao.findById(id));
            req.setAttribute("order", orderDao.findByTaskId(id));
            req.getRequestDispatcher("/jsp/task-detail.jsp").forward(req, resp);
            return;
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");

        if ("publish".equals(action)) {
            if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }
            Task t = new Task();
            t.setTitle(req.getParameter("title"));
            String desc = req.getParameter("description");
            String expectedTime = req.getParameter("expectedTime");
            String contact = req.getParameter("contact");
            StringBuilder fullDesc = new StringBuilder(desc == null ? "" : desc);
            if (expectedTime != null && !expectedTime.trim().isEmpty()) {
                fullDesc.append("\n【期望完成时间】").append(expectedTime.trim());
            }
            if (contact != null && !contact.trim().isEmpty()) {
                fullDesc.append("\n【联系方式】").append(contact.trim());
            }
            t.setDescription(fullDesc.toString());
            t.setTaskType(req.getParameter("taskType"));
            t.setLocation(guessLocation(fullDesc.toString()));
            t.setReward(new BigDecimal(req.getParameter("reward")));
            t.setPublisherId(user.getId());
            taskService.publish(t);
            resp.sendRedirect(req.getContextPath() + "/task?action=list");
            return;
        }
        if ("accept".equals(action)) {
            if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }
            Integer taskId = Integer.parseInt(req.getParameter("taskId"));
            boolean ok = taskService.accept(taskId, user.getId());
            req.getSession().setAttribute("msg", ok ? "接单成功！请及时完成任务" : "接单失败，任务可能已被接走");
            resp.sendRedirect(req.getContextPath() + "/task?action=detail&id=" + taskId);
            return;
        }
        if ("finish".equals(action)) {
            Integer taskId = Integer.parseInt(req.getParameter("taskId"));
            taskService.finish(taskId);
            resp.sendRedirect(req.getContextPath() + "/task?action=detail&id=" + taskId);
            return;
        }
        if ("cancel".equals(action)) {
            if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }
            Integer taskId = Integer.parseInt(req.getParameter("taskId"));
            taskService.cancel(taskId, user.getId());
            resp.sendRedirect(req.getContextPath() + "/task?action=myPublished");
            return;
        }
    }
}

