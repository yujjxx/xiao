<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<title>任务大厅 - 校园跑腿</title>
<div class="container">

    <div class="page-head">
        <h1>任务大厅</h1>
        <p>浏览校园任务，选择适合你的跑腿订单</p>
    </div>

    <div class="hall-layout">
        <!-- 左侧筛选 -->
        <aside class="side-filter">
            <div class="filter-group">
                <h4>任务类型</h4>
                <ul>
                    <li><a href="${pageContext.request.contextPath}/task?action=list" class="${empty param.type ? 'active' : ''}"><span class="ico">📋</span>全部任务</a></li>
                    <li><a href="${pageContext.request.contextPath}/task?action=list&type=代购" class="${param.type=='代购' ? 'active' : ''}"><span class="ico">🍱</span>食堂代取</a></li>
                    <li><a href="${pageContext.request.contextPath}/task?action=list&type=代取" class="${param.type=='代取' ? 'active' : ''}"><span class="ico">📦</span>快递代取</a></li>
                    <li><a href="${pageContext.request.contextPath}/task?action=list&type=代送" class="${param.type=='代送' ? 'active' : ''}"><span class="ico">📚</span>图书馆服务</a></li>
                    <li><a href="${pageContext.request.contextPath}/task?action=list&type=代排队" class="${param.type=='代排队' ? 'active' : ''}"><span class="ico">👥</span>代排队</a></li>
                    <li><a href="${pageContext.request.contextPath}/task?action=list&type=其他" class="${param.type=='其他' ? 'active' : ''}"><span class="ico">✨</span>其他</a></li>
                </ul>
            </div>
            <hr>
            <div class="filter-group">
                <h4>时间</h4>
                <div class="mini-chips">
                    <a href="javascript:;" class="active" data-time-filter="all">全部</a>
                    <a href="javascript:;" data-time-filter="today">今天</a>
                    <a href="javascript:;" data-time-filter="week">本周</a>
                </div>
            </div>
            <div class="filter-group">
                <h4>报酬区间</h4>
                <div class="mini-chips">
                    <a href="javascript:;" class="active" data-reward-filter="all">不限</a>
                    <a href="javascript:;" data-reward-filter="low">¥0-5</a>
                    <a href="javascript:;" data-reward-filter="mid">¥5-10</a>
                    <a href="javascript:;" data-reward-filter="high">¥10以上</a>
                </div>
            </div>
        </aside>

        <!-- 右侧任务卡片 -->
        <section>
            <c:if test="${not empty msg}">
                <div class="msg msg-success">${msg}</div>
            </c:if>
            <div class="hall-topbar">
                <div class="chip-row">
                    <a class="chip ${empty status ? 'active' : ''}" href="${pageContext.request.contextPath}/task?action=list">全部任务</a>
                    <a class="chip ${status=='PENDING' ? 'active' : ''}" href="${pageContext.request.contextPath}/task?action=list&status=PENDING">待接单</a>
                    <a class="chip ${status=='ACCEPTED' ? 'active' : ''}" href="${pageContext.request.contextPath}/task?action=list&status=ACCEPTED">进行中</a>
                    <a class="chip ${status=='COMPLETED' ? 'active' : ''}" href="${pageContext.request.contextPath}/task?action=list&status=COMPLETED">已完成</a>
                </div>
                <div style="color:var(--muted);font-size:13px;">共 ${fn:length(list)} 个任务</div>
            </div>

            <div class="task-grid">
                <c:forEach items="${list}" var="t">
                <article class="task-card" data-created="${t.createTime}" data-reward="${t.reward}">
                    <div class="tags">
                        <span class="tag">${t.taskType}</span>
                        <span class="tag soft status-${t.status}">
                            <c:if test="${t.status=='PENDING'}">待接单</c:if>
                            <c:if test="${t.status=='ACCEPTED'}">进行中</c:if>
                            <c:if test="${t.status=='COMPLETED'}">已完成</c:if>
                            <c:if test="${t.status=='CANCELLED'}">已取消</c:if>
                        </span>
                    </div>
                    <h3>${t.title}</h3>
                    <p class="info">
                        📍 ${empty t.location ? '地点待定' : t.location}<br>
                        🕐 ${fn:replace(t.createTime, 'T', ' ')} · 发布人 ${t.publisherName}
                    </p>
                    <div class="bottom">
                        <span class="price">¥${t.reward}</span>
                        <a class="btn btn-outline" href="${pageContext.request.contextPath}/task?action=detail&id=${t.id}">查看详情</a>
                        <c:if test="${t.status=='PENDING'}">
                            <c:choose>
                                <c:when test="${not empty loginUser}">
                                <form method="post" action="${pageContext.request.contextPath}/task" style="margin:0;">
                                    <input type="hidden" name="action" value="accept">
                                    <input type="hidden" name="taskId" value="${t.id}">
                                    <button type="submit" class="btn btn-primary">立即接单</button>
                                </form>
                                </c:when>
                                <c:otherwise>
                                <a class="btn btn-primary" href="${pageContext.request.contextPath}/jsp/login.jsp">立即接单</a>
                                </c:otherwise>
                            </c:choose>
                        </c:if>
                    </div>
                </article>
                </c:forEach>

                <c:if test="${empty list}">
                    <div class="card" style="grid-column:1/-1;text-align:center;color:var(--muted);padding:50px;">
                        暂无任务，快去<a href="${pageContext.request.contextPath}/task?action=publishPage" style="color:var(--primary);">发布一个</a>吧
                    </div>
                </c:if>
            </div>
        </section>
    </div>
</div>
<script>
(function () {
    var cards = Array.prototype.slice.call(document.querySelectorAll('.task-card'));
    var timeKey = 'all', rewardKey = 'all';
    function inTime(raw) {
        if (timeKey === 'all' || !raw) return true;
        var d = new Date(String(raw).replace('T', ' '));
        if (isNaN(d.getTime())) return true;
        var now = new Date();
        var days = (now.getTime() - d.getTime()) / 86400000;
        return timeKey === 'today' ? days < 1 : days < 7;
    }
    function inReward(raw) {
        var v = Number(raw) || 0;
        if (rewardKey === 'all') return true;
        if (rewardKey === 'low') return v < 5;
        if (rewardKey === 'mid') return v >= 5 && v <= 10;
        return v > 10;
    }
    function apply() {
        cards.forEach(function (c) {
            c.style.display = (inTime(c.getAttribute('data-created')) && inReward(c.getAttribute('data-reward'))) ? '' : 'none';
        });
    }
    function bind(attr, setter) {
        Array.prototype.forEach.call(document.querySelectorAll('[data-' + attr + '-filter]'), function (a) {
            a.addEventListener('click', function () {
                var group = a.parentNode.querySelectorAll('a');
                Array.prototype.forEach.call(group, function (x) { x.classList.remove('active'); });
                a.classList.add('active');
                setter(a.getAttribute('data-' + attr + '-filter'));
                apply();
            });
        });
    }
    bind('time', function (v) { timeKey = v; });
    bind('reward', function (v) { rewardKey = v; });
})();
</script>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

