<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>评价中心 - 校园跑腿</title>
<div class="container">
    <c:if test="${not empty msg}">
        <div class="msg">${msg}</div>
    </c:if>
    <div class="section-header">
        <h2>⭐ 评价中心</h2>
    </div>
    <table>
        <tr><th>ID</th><th>任务ID</th><th>评价人</th><th>被评人</th><th>评分</th><th>评价内容</th><th>时间</th></tr>
        <c:forEach items="${list}" var="r">
        <tr>
            <td>${r.id}</td>
            <td>${r.taskId}</td>
            <td>${r.reviewerId}</td>
            <td>${r.revieweeId}</td>
            <td><span class="score">${r.score} ★</span></td>
            <td style="max-width:300px;overflow:hidden;text-overflow:ellipsis;white-space:nowrap;" title="${r.content}">${r.content}</td>
            <td>${r.createTime}</td>
        </tr>
        </c:forEach>
        <c:if test="${empty list}">
            <tr><td colspan="7" style="text-align:center;color:#999;padding:30px;">暂无评价</td></tr>
        </c:if>
    </table>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

