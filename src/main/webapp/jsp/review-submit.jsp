<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>提交评价 - 校园跑腿</title>
<div class="container">
    <c:if test="${not empty task}">
        <div class="card" style="max-width:600px;margin:0 auto;">
            <h3>⭐ 评价任务：${task.title}</h3>
            <form method="post" action="${pageContext.request.contextPath}/review">
                <input type="hidden" name="taskId" value="${task.id}">
                <div class="form-group">
                    <label>评分 *</label>
                    <select name="score" required>
                        <option value="5">⭐⭐⭐⭐⭐ 非常好</option>
                        <option value="4">⭐⭐⭐⭐ 好</option>
                        <option value="3" selected>⭐⭐⭐ 一般</option>
                        <option value="2">⭐⭐ 较差</option>
                        <option value="1">⭐ 很差</option>
                    </select>
                </div>
                <div class="form-group">
                    <label>评价内容</label>
                    <textarea name="content" placeholder="说点什么吧！比如速度、态度等..." maxlength="500"></textarea>
                </div>
                <button type="submit" class="btn btn-primary" style="width:100%;padding:12px;">✅ 提交评价</button>
            </form>
        </div>
    </c:if>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

