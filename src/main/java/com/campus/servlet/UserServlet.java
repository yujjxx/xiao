package com.campus.servlet;

import com.campus.bean.User;
import com.campus.service.UserService;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import java.io.IOException;

@WebServlet("/user")
public class UserServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("logout".equals(action)) {
            req.getSession().invalidate();
            resp.sendRedirect(req.getContextPath() + "/index.jsp");
            return;
        }
        if ("profile".equals(action)) {
            User u = (User) req.getSession().getAttribute("loginUser");
            if (u != null) {
                User fresh = userService.findById(u.getId());
                req.getSession().setAttribute("loginUser", fresh);
            }
            req.getRequestDispatcher("/jsp/profile.jsp").forward(req, resp);
            return;
        }
        req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("login".equals(action)) {
            String username = req.getParameter("username");
            String password = req.getParameter("password");
            User u = userService.login(username, password);
            if (u != null) {
                req.getSession().setAttribute("loginUser", u);
                resp.sendRedirect(req.getContextPath() + "/index.jsp");
            } else {
                req.setAttribute("msg", "用户名或密码错误");
                req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
            }
            return;
        }
        if ("register".equals(action)) {
            User u = new User();
            u.setUsername(req.getParameter("username"));
            u.setPassword(req.getParameter("password"));
            u.setNickname(req.getParameter("nickname"));
            u.setPhone(req.getParameter("phone"));
            u.setRole(req.getParameter("role"));
            boolean ok = userService.register(u);
            req.setAttribute("msg", ok ? "注册成功，请登录" : "注册失败，用户名可能已存在");
            req.getRequestDispatcher("/jsp/login.jsp").forward(req, resp);
            return;
        }
    }
}

