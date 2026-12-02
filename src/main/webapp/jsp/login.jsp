<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>登录/注册 - 校园跑腿</title>
<div class="container">
    <div class="auth-wrapper">
        <c:if test="${not empty msg}">
            <div class="msg">${msg}</div>
        </c:if>

        <div class="auth-card">
            <div class="auth-tabs">
                <button type="button" class="auth-tab active" onclick="switchTab('login')">登录</button>
                <button type="button" class="auth-tab" onclick="switchTab('register')">注册</button>
            </div>

            <form id="loginForm" method="post" action="${pageContext.request.contextPath}/user">
                <input type="hidden" name="action" value="login">
                <div class="form-group">
                    <label>用户名</label>
                    <input type="text" name="username" required placeholder="请输入用户名">
                </div>
                <div class="form-group">
                    <label>密码</label>
                    <input type="password" name="password" required placeholder="请输入密码">
                </div>
                <button type="submit" class="btn btn-primary" style="width:100%;padding:12px;">登 录</button>
            </form>

            <form id="registerForm" method="post" action="${pageContext.request.contextPath}/user" style="display:none;">
                <input type="hidden" name="action" value="register">
                <div class="form-group">
                    <label>用户名 *</label>
                    <input type="text" name="username" required placeholder="4-20位字母数字">
                </div>
                <div class="form-group">
                    <label>密码 *</label>
                    <input type="password" name="password" required placeholder="至少6位">
                </div>
                <div class="form-group">
                    <label>昵称 *</label>
                    <input type="text" name="nickname" required placeholder="显示给其他用户的名称">
                </div>
                <div class="form-group">
                    <label>手机号</label>
                    <input type="text" name="phone" placeholder="选填">
                </div>
                <div class="form-group">
                    <label>身份</label>
                    <select name="role">
                        <option value="BOTH">两者都是</option>
                        <option value="PUBLISHER">只发任务</option>
                        <option value="TAKER">只接单</option>
                    </select>
                </div>
                <button type="submit" class="btn btn-primary" style="width:100%;padding:12px;">注 册</button>
            </form>
        </div>
    </div>
</div>

<script>
function switchTab(tab) {
    document.querySelectorAll('.auth-tab').forEach(function(el){ el.classList.remove('active'); });
    if (tab === 'login') {
        document.querySelectorAll('.auth-tab')[0].classList.add('active');
        document.getElementById('loginForm').style.display = 'block';
        document.getElementById('registerForm').style.display = 'none';
    } else {
        document.querySelectorAll('.auth-tab')[1].classList.add('active');
        document.getElementById('loginForm').style.display = 'none';
        document.getElementById('registerForm').style.display = 'block';
    }
}
</script>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

