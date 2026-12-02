<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>联系我们 - 校园跑腿</title>
<div class="container">

    <div class="page-head">
        <h1>联系我们</h1>
        <p>遇到问题？我们会尽快为你提供帮助</p>
    </div>

    <c:if test="${not empty sent}">
        <div class="msg msg-success">留言已收到，我们会尽快回复你！</div>
    </c:if>

    <div class="contact-grid">
        <div class="contact-info">
            <div class="ci-item">
                <div class="ci-ico">✉</div>
                <div><b>客服邮箱</b><span>support@campusrun.edu</span></div>
            </div>
            <div class="ci-item">
                <div class="ci-ico">◷</div>
                <div><b>服务时间</b><span>周一至周日 10:00 - 22:00</span></div>
            </div>
            <div class="ci-item">
                <div class="ci-ico">⌖</div>
                <div><b>校园地址</b><span>学生服务中心 203 室</span></div>
            </div>
        </div>

        <form class="contact-form" method="post" action="${pageContext.request.contextPath}/contact">
            <input type="hidden" name="action" value="message">
            <div class="form-group">
                <label for="name">你的姓名</label>
                <input type="text" id="name" name="name" required placeholder="请输入姓名">
            </div>
            <div class="form-group">
                <label for="contact">联系方式</label>
                <input type="text" id="contact" name="contact" required placeholder="手机号或邮箱">
            </div>
            <div class="form-group">
                <label for="type">问题类型</label>
                <select id="type" name="type">
                    <option value="建议">建议</option>
                    <option value="投诉">投诉</option>
                    <option value="任务问题">任务问题</option>
                </select>
            </div>
            <div class="form-group">
                <label for="content">留言内容</label>
                <textarea id="content" name="content" required placeholder="请详细描述你的问题"></textarea>
            </div>
            <button type="submit" class="btn btn-primary btn-lg btn-block">提交留言</button>
        </form>
    </div>

    <div class="faq">
        <h4>FAQ</h4>
        <details><summary>如何发布任务？</summary><p>登录后点击顶部「发布任务」，填写任务类型、标题、描述和报酬，提交后任务会出现在任务大厅，等待跑腿小哥接单。</p></details>
        <details><summary>接单后可以取消吗？</summary><p>已接单的任务请在「我的订单」中查看详情并与发布人沟通，请勿随意取消，以免影响信用分。</p></details>
        <details><summary>报酬如何结算？</summary><p>任务完成后由发布方在结算中心确认支付，报酬会转入接单人的账户余额。</p></details>
        <details><summary>遇到问题怎么办？</summary><p>可通过本页留言表单或客服邮箱联系我们，服务时间内会尽快回复。</p></details>
    </div>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

