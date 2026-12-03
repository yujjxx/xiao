<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<title>任务详情 - 校园跑腿</title>
<div class="container">
    <c:if test="${not empty msg}">
        <div class="msg">${msg}</div>
    </c:if>
    <c:if test="${not empty task}">
        <div class="detail-card">
            <h2>${task.title}</h2>
            <div class="detail-meta">
                <span class="status status-${task.status}">
                    <c:if test="${task.status=='PENDING'}">待接单</c:if>
                    <c:if test="${task.status=='ACCEPTED'}">进行中</c:if>
                    <c:if test="${task.status=='COMPLETED'}">已完成</c:if>
                    <c:if test="${task.status=='CANCELLED'}">已取消</c:if>
                </span>
                <span class="reward-lg">¥${task.reward}</span>
            </div>
            <div class="detail-info">
                <p><strong>任务类型：</strong>${task.taskType}</p>
                <p><strong>任务地点：</strong>${task.location}</p>
                <p><strong>发布人：</strong>${task.publisherName}（ID: ${task.publisherId}）</p>
                <p><strong>发布时间：</strong>${fn:replace(task.createTime, 'T', ' ')}</p>
                <c:if test="${not empty task.takerName}">
                    <p><strong>接单人：</strong>${task.takerName}（ID: ${task.takerId}）</p>
                </c:if>
            </div>
            <div class="detail-desc">
                <strong>详细描述：</strong>
                <p>${task.description}</p>
            </div>

            <div class="detail-actions">
                <c:choose>
                    <c:when test="${task.status=='PENDING' and not empty loginUser and loginUser.id != task.publisherId}">
                        <form method="post" action="${pageContext.request.contextPath}/task">
                            <input type="hidden" name="action" value="accept">
                            <input type="hidden" name="taskId" value="${task.id}">
                            <button type="submit" class="btn btn-primary btn-lg">🤝 我要接单</button>
                        </form>
                    </c:when>
                    <c:when test="${task.status=='PENDING' and not empty loginUser and loginUser.id == task.publisherId}">
                        <form method="post" action="${pageContext.request.contextPath}/task">
                            <input type="hidden" name="action" value="cancel">
                            <input type="hidden" name="taskId" value="${task.id}">
                            <button type="submit" class="btn btn-outline">取消任务</button>
                        </form>
                    </c:when>
                    <c:when test="${task.status=='ACCEPTED' and not empty loginUser and loginUser.id == task.takerId}">
                        <form method="post" action="${pageContext.request.contextPath}/task">
                            <input type="hidden" name="action" value="finish">
                            <input type="hidden" name="taskId" value="${task.id}">
                            <button type="submit" class="btn btn-primary btn-lg">✅ 完成任务</button>
                        </form>
                    </c:when>
                </c:choose>

                <c:if test="${task.status=='ACCEPTED' and not empty order}">
                    <div class="order-info">
                        <h4>💰 结算单（金额：¥${order.amount}）</h4>
                        <p>状态：
                            <span class="status status-${order.status}">
                                <c:if test="${order.status=='UNPAID'}">待支付</c:if>
                                <c:if test="${order.status=='PAID'}">已支付</c:if>
                            </span>
                        </p>
                        <c:if test="${order.status=='UNPAID' and not empty loginUser and loginUser.id == task.publisherId}">
                            <form method="post" action="${pageContext.request.contextPath}/order">
                                <input type="hidden" name="action" value="pay">
                                <input type="hidden" name="orderId" value="${order.id}">
                                <button type="submit" class="btn btn-primary">💳 立即支付</button>
                            </form>
                        </c:if>
                    </div>
                </c:if>

                <c:if test="${task.status=='COMPLETED' and not empty loginUser and loginUser.id == task.publisherId}">
                    <a class="btn btn-primary" href="${pageContext.request.contextPath}/review?action=submitPage&taskId=${task.id}">⭐ 去评价</a>
                </c:if>
            </div>
        </div>
    </c:if>
</div>
<footer>© 2026 昆明学院跑腿平台</footer>
</body>
</html>

