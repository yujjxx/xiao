<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>个人中心 - 校园跑腿</title>
<div class="container">
    <c:if test="${not empty msg}">
        <div class="msg">${msg}</div>
    </c:if>
    <c:if test="${not empty loginUser}">
        <div class="profile-card">
            <div class="profile-header">
                <div class="avatar">👤</div>
                <div>
                    <h2>${loginUser.nickname}</h2>
                    <p class="text-muted">@${loginUser.username} · ID: ${loginUser.id}</p>
                    <p class="text-muted">手机：${loginUser.phone}</p>
                    <p class="text-muted">身份：
                        <c:if test="${loginUser.role=='BOTH'}">发布者 & 跑腿小哥</c:if>
                        <c:if test="${loginUser.role=='PUBLISHER'}">发布者</c:if>
                        <c:if test="${loginUser.role=='TAKER'}">跑腿小哥</c:if>
                    </p>
                </div>
            </div>
            <div class="profile-stats">
                <div class="stat-item">
                    <div class="stat-value">¥${loginUser.balance}</div>
                    <div class="stat-label">账户余额</div>
                </div>
                <div class="stat-item">
                    <div class="stat-value">${loginUser.creditScore}</div>
                    <div class="stat-label">信用评分</div>
                </div>
            </div>
            <div class="profile-actions">
                <a class="btn btn-outline" href="${pageContext.request.contextPath}/task?action=myPublished">📂 我的任务</a>
                <a class="btn btn-outline" href="${pageContext.request.contextPath}/order?tab=publisher">💳 结算中心</a>
                <a class="btn btn-outline" href="${pageContext.request.contextPath}/review?action=my">⭐ 我的评价</a>
            </div>
        </div>
    </c:if>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

