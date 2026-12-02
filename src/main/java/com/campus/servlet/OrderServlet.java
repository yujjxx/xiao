package com.campus.servlet;

import com.campus.bean.OrderInfo;
import com.campus.bean.User;
import com.campus.dao.OrderDao;
import com.campus.service.OrderService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/order")
public class OrderServlet extends HttpServlet {

    private final OrderDao orderDao = new OrderDao();
    private final OrderService orderService = new OrderService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }

        String tab = req.getParameter("tab");
        if ("taker".equals(tab)) {
            req.setAttribute("list", orderDao.findByTaker(user.getId()));
            req.setAttribute("tab", "taker");
        } else {
            req.setAttribute("list", orderDao.findByPublisher(user.getId()));
            req.setAttribute("tab", "publisher");
        }
        req.getRequestDispatcher("/jsp/order-list.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        User user = (User) session.getAttribute("loginUser");
        if (user == null) { resp.sendRedirect(req.getContextPath() + "/jsp/login.jsp"); return; }

        String action = req.getParameter("action");
        if ("pay".equals(action)) {
            Integer orderId = Integer.parseInt(req.getParameter("orderId"));
            boolean ok = orderService.pay(orderId, user.getId());
            session.setAttribute("msg", ok ? "支付成功！金额已转给跑腿小哥" : "支付失败，余额不足或订单状态异常");
            resp.sendRedirect(req.getContextPath() + "/order?tab=publisher");
        }
    }
}

