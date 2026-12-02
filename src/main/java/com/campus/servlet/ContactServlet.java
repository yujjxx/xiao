package com.campus.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/** 联系我们：接收留言（课程设计演示，仅记录到控制台并回显成功） */
@WebServlet("/contact")
public class ContactServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String name = req.getParameter("name");
        String contact = req.getParameter("contact");
        String type = req.getParameter("type");
        String content = req.getParameter("content");
        System.out.println("[留言] " + name + " / " + contact + " / " + type + " / " + content);
        req.setAttribute("sent", true);
        req.getRequestDispatcher("/contact.jsp").forward(req, resp);
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.getRequestDispatcher("/contact.jsp").forward(req, resp);
    }
}

