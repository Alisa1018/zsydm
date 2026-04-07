<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="cn.bmxt.util.DatetimeUtil" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/student/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">我的登录历史</h1>
    <div id="right-area">
      <%@ include file="/student/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 查看登录历史记录：</span>
        <span class="text-red">（注：仅显示最近的20条记录）</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th>
          <th>用户名</th>
          <th>用户组</th>
          <th>登录时间</th>
          <th>登录ip</th>
        </tr>
        <c:forEach var="log" items="${logs}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td>${log.log_username}</td>
            <td>${log.log_group}</td>
            <td>${DatetimeUtil.stamp2ds(log.log_timestamp)}</td>
            <td>${log.log_ip}</td>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</section>
<%@ include file="/includes/page-bottom.jsp" %>