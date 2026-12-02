<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<title>发布任务 - 校园跑腿</title>
<div class="container">

    <div class="page-head">
        <h1>发布新任务</h1>
        <p>填写任务信息，等待校园跑腿小哥接单</p>
    </div>

    <div class="publish-layout">
        <form class="form-card" method="post" action="${pageContext.request.contextPath}/task">
            <input type="hidden" name="action" value="publish">

            <div class="form-group">
                <label for="taskType">任务类型</label>
                <select id="taskType" name="taskType" required>
                    <option value="">代取代购、代排队、代送物品等</option>
                    <option value="代购">🍱 食堂代取 / 代购</option>
                    <option value="代取">📦 快递代取</option>
                    <option value="代送">📚 图书馆 / 代送</option>
                    <option value="代排队">👥 代排队</option>
                    <option value="其他">✨ 其他</option>
                </select>
            </div>

            <div class="form-group">
                <label for="title">任务标题</label>
                <input type="text" id="title" name="title" required maxlength="100"
                       placeholder="例如：帮我从食堂带一份午餐">
            </div>

            <div class="form-group">
                <label for="description">任务描述</label>
                <textarea id="description" name="description"
                          placeholder="说明地点、物品、时间要求等"></textarea>
            </div>

    <div class="row-2">
        <div class="form-group">
            <label for="expectedTime">期望完成时间</label>
            <input type="text" id="expectedTime" name="expectedTime" placeholder="选择日期和时间段">
        </div>
        <div class="form-group">
            <label for="reward">任务报酬（元）</label>
            <input type="number" id="reward" name="reward" step="0.5" min="0.5" required
                   placeholder="设置合理报酬">
        </div>
    </div>

            <div class="form-group">
                <label for="contact">联系方式</label>
                <input type="text" id="contact" name="contact" placeholder="手机号或微信号">
            </div>

            <div class="form-actions">
                <button type="reset" class="btn btn-outline">保存草稿</button>
                <button type="submit" class="btn btn-primary btn-lg">立即发布</button>
            </div>
        </form>

        <aside class="tip-card">
            <h4>发布提示</h4>
            <div class="tip"><span class="dot">!</span><div><strong>信息越清楚，接单越快</strong>写清地点与物品细节</div></div>
            <div class="tip"><span class="dot">✓</span><div><strong>请保持联系方式畅通</strong>方便跑腿小哥联系你</div></div>
            <div class="tip"><span class="dot">✓</span><div><strong>任务完成后及时结算</strong>信用分越高越受欢迎</div></div>
        </aside>
    </div>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

