package com.campus.util;

import javax.servlet.*;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;

import java.io.IOException;

@WebFilter("/*")
public class EncodingFilter implements Filter {
    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpReq = (HttpServletRequest) req;
        String path = httpReq.getRequestURI();

        // 请求编码统一 UTF-8（表单、参数）
        req.setCharacterEncoding("UTF-8");

        // 只对动态页面设置 HTML 输出编码；
        // 静态资源（css/js/图片等）必须保持正确的 MIME 类型，否则样式表会被浏览器拒绝加载
        boolean staticResource = path.matches(".*\\.(css|js|png|jpg|jpeg|gif|svg|ico|woff2?|ttf)(\\?.*)?$");
        if (!staticResource) {
            res.setCharacterEncoding("UTF-8");
            res.setContentType("text/html;charset=UTF-8");
        }

        chain.doFilter(req, res);
    }
}

