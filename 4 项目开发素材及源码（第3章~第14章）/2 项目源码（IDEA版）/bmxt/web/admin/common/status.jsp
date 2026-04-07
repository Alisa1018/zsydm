<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">系统状态</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 系统当前状态：</span>
      </div>
      <table class="data-table">
        <tr><th>状态</th><th>值</th></tr>
        <tr><td>在线人数</td><td>${onlineCount}</td></tr>
        <tr><td>当前阶段</td><td>${currentPhase.phase_number} : ${currentPhase.phase_name}</td></tr>
        <tr><td>管理员数</td><td>${status.adminCount}</td></tr>
        <tr><td>注册用户数</td><td>${status.studentCount}</td></tr>
        <tr><td>报名人数</td><td>${status.enrollCount}</td></tr>
        <tr><td>确认缴费人数</td><td>${status.confirmCount}</td></tr>
      </table>
    </div>
  </div>
</section>
<%@ include file="/includes/page-bottom.jsp" %>