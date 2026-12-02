<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ include file="/WEB-INF/header.jspf" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<title>我的订单 - 校园跑腿</title>
<div class="container">

    <div class="page-head">
        <h1>我的订单</h1>
        <p>查看任务进度，管理你的发布与接单记录</p>
    </div>

    <c:if test="${not empty msg}">
        <div class="msg msg-success">${msg}</div>
    </c:if>

    <div class="user-strip compact">
        <div class="avatar">👤</div>
        <div>
            <div class="u-name">${loginUser.nickname}</div>
            <div style="color:var(--muted);font-size:12px;">校园用户</div>
        </div>
        <div class="u-stat">信用分 <b>${loginUser.rating}</b></div>
        <div class="u-stat">完成率 <b>${empty list ? 0 : (completedCount * 100 / fn:length(list))}%</b></div>
    </div>

    <div class="order-layout">
        <section>
            <div class="tab-links">
                <a class="${tab=='published' ? 'active' : ''}" href="${pageContext.request.contextPath}/task?action=myPublished">我发布的</a>
                <a class="${tab=='accepted' ? 'active' : ''}" href="${pageContext.request.contextPath}/task?action=myAccepted">我接单的</a>
                <a class="tab-extra" href="${pageContext.request.contextPath}/order?tab=publisher">结算中心 →</a>
            </div>

            <div class="order-grid">
                <c:forEach items="${list}" var="t">
                <article class="order-card">
                    <h4>${t.title}</h4>
                    <div class="row">
                        <span class="status status-${t.status}">
                            <c:if test="${t.status=='PENDING'}">待接单</c:if>
                            <c:if test="${t.status=='ACCEPTED'}">进行中</c:if>
                            <c:if test="${t.status=='COMPLETED'}">已完成</c:if>
                            <c:if test="${t.status=='CANCELLED'}">已取消</c:if>
                        </span>
                        <span class="price" style="color:var(--primary);font-weight:800;">¥${t.reward}</span>
                    </div>
                    <div class="row"><span class="label">📍 ${empty t.location ? '地点待定' : t.location}</span></div>
                    <div class="row"><span class="label">📦 ${t.taskType} · ${fn:replace(t.createTime, 'T', ' ')}</span></div>
                    <div class="ops">
                        <a class="btn btn-outline" href="${pageContext.request.contextPath}/task?action=detail&id=${t.id}">联系对方</a>
                        <c:if test="${t.status=='PENDING' and tab=='published'}">
                            <form method="post" action="${pageContext.request.contextPath}/task" style="margin:0;flex:1;">
                                <input type="hidden" name="action" value="cancel">
                                <input type="hidden" name="taskId" value="${t.id}">
                                <button type="submit" class="btn btn-outline btn-block">撤销任务</button>
                            </form>
                        </c:if>
                        <c:if test="${t.status=='ACCEPTED'}">
                        <form method="post" action="${pageContext.request.contextPath}/task" style="margin:0;flex:1;">
                            <input type="hidden" name="action" value="finish">
                            <input type="hidden" name="taskId" value="${t.id}">
                            <button type="submit" class="btn btn-primary btn-block">确认完成</button>
                        </form>
                        </c:if>
                        <c:if test="${t.status=='COMPLETED' or t.status=='CANCELLED'}">
                            <a class="btn btn-primary" href="${pageContext.request.contextPath}/task?action=detail&id=${t.id}">查看详情</a>
                        </c:if>
                    </div>
                </article>
                </c:forEach>

                <c:if test="${empty list}">
                    <div class="card" style="grid-column:1/-1;text-align:center;color:var(--muted);padding:44px;">
                        暂无任务记录，去<a href="${pageContext.request.contextPath}/task?action=list" style="color:var(--primary);">任务大厅</a>看看吧
                    </div>
                </c:if>
            </div>
        </section>

        <aside class="stat-card">
            <h4>订单状态</h4>
            <div class="stat-row">
                <div class="s-ico" style="background:#fff4e2;color:#c8811a;">⏳</div>
                <span class="s-name">待接单</span>
                <span class="s-num">${pendingCount}</span>
            </div>
            <div class="stat-row">
                <div class="s-ico" style="background:#e7f6f3;color:var(--primary-dark);">🔄</div>
                <span class="s-name">进行中</span>
                <span class="s-num">${acceptedCount}</span>
            </div>
            <div class="stat-row">
                <div class="s-ico" style="background:#eaf6ec;color:#3a8f52;">✅</div>
                <span class="s-name">已完成</span>
                <span class="s-num">${completedCount}</span>
            </div>
            <div class="stat-row">
                <div class="s-ico" style="background:#f3f5f7;color:var(--ink-2);">📋</div>
                <span class="s-name">全部任务</span>
                <span class="s-num">${fn:length(list)}</span>
            </div>
        </aside>
    </div>
</div>
<footer>© 2026 校园跑腿系统 · JavaEE 课程设计</footer>
</body>
</html>

