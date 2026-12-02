<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>首页 - 校园跑腿</title>
<div class="container">
    <c:if test="${not empty msg}">
        <div class="msg">${msg}</div>
    </c:if>

    <div class="hero">
        <h1>🏫 校园跑腿，让生活更轻松</h1>
        <p>发布任务，找人帮你代取快递、代购午餐；或者成为跑腿小哥，赚取零花钱！</p>
        <c:if test="${not empty loginUser}">
            <a class="btn btn-primary btn-lg" href="${pageContext.request.contextPath}/task?action=publishPage">📝 发布新任务</a>
            <a class="btn btn-outline btn-lg" href="${pageContext.request.contextPath}/task?action=list">🔍 浏览任务大厅</a>
        </c:if>
        <c:if test="${empty loginUser}">
            <a class="btn btn-primary btn-lg" href="${pageContext.request.contextPath}/user">🚀 立即注册</a>
        </c:if>
    </div>

    <div class="features">
        <div class="feature-card">
            <div class="icon">📋</div>
            <h3>发布任务</h3>
            <p>快速发布代购、代取、代排队等各类校园跑腿需求</p>
        </div>
        <div class="feature-card">
            <div class="icon">🤝</div>
            <h3>一键接单</h3>
            <p>校园跑腿小哥自由接单，灵活安排课余时间</p>
        </div>
        <div class="feature-card">
            <div class="icon">💳</div>
            <h3>安全结算</h3>
            <p>任务完成后线上支付结算，余额实时到账</p>
        </div>
        <div class="feature-card">
            <div class="icon">⭐</div>
            <h3>信用评价</h3>
            <p>双向评价体系，打造可信的校园服务生态</p>
        </div>
    </div>

    <div class="section">
        <h2>🔥 最新任务</h2>
        <c:set var="list" value="${taskDao != null ? null : null}"/>
        <jsp:useBean id="taskDao" class="com.campus.dao.TaskDao" scope="request"/>
        <c:forEach items="${taskDao.findByStatus('PENDING')}" var="t" begin="0" end="4">
            <a class="task-card-mini" href="${pageContext.request.contextPath}/task?action=detail&id=${t.id}">
                <div class="task-card-mini-title">${t.title}</div>
                <div class="task-card-mini-meta">
                    <span>📍 ${t.location}</span>
                    <span class="reward">¥${t.reward}</span>
                </div>
            </a>
        </c:forEach>
        <div style="margin-top:16px;">
            <a class="btn btn-outline" href="${pageContext.request.contextPath}/task?action=list">查看全部任务 →</a>
        </div>
    </div>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

