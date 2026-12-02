<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>结算中心 - 校园跑腿</title>
<div class="container">
    <c:if test="${not empty msg}">
        <div class="msg">${msg}</div>
    </c:if>
    <div class="section-header">
        <h2>💰 结算中心</h2>
        <div class="filter-bar">
            <a class="btn btn-sm ${tab=='publisher' ? 'btn-primary' : 'btn-outline'}" href="${pageContext.request.contextPath}/order?tab=publisher">待付款</a>
            <a class="btn btn-sm ${tab=='taker' ? 'btn-primary' : 'btn-outline'}" href="${pageContext.request.contextPath}/order?tab=taker">待收款</a>
        </div>
    </div>
    <table>
        <tr><th>订单ID</th><th>任务ID</th><th>金额</th><th>付款人</th><th>收款人</th><th>状态</th><th>操作</th></tr>
        <c:forEach items="${list}" var="o">
        <tr>
            <td>${o.id}</td>
            <td>${o.taskId}</td>
            <td class="reward">¥${o.amount}</td>
            <td>${o.publisherId}</td>
            <td>${o.takerId}</td>
            <td>
                <span class="status status-${o.status}">
                    <c:if test="${o.status=='UNPAID'}">待支付</c:if>
                    <c:if test="${o.status=='PAID'}">已支付</c:if>
                </span>
            </td>
            <td>
                <c:if test="${o.status=='UNPAID' and tab=='publisher'}">
                    <form method="post" action="${pageContext.request.contextPath}/order" style="display:inline;">
                        <input type="hidden" name="action" value="pay">
                        <input type="hidden" name="orderId" value="${o.id}">
                        <button type="submit" class="btn btn-sm btn-primary">💳 支付</button>
                    </form>
                </c:if>
                <a class="btn btn-sm btn-outline" href="${pageContext.request.contextPath}/task?action=detail&id=${o.taskId}">查看任务</a>
            </td>
        </tr>
        </c:forEach>
        <c:if test="${empty list}">
            <tr><td colspan="7" style="text-align:center;color:#999;padding:30px;">暂无订单</td></tr>
        </c:if>
    </table>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

