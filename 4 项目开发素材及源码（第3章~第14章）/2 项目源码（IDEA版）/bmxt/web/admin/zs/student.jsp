<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">考生密码重置</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 查询考生：</span>
        <span class="text-red">（* 支持模糊查询，最多显示10条结果）</span>
      </div>
      <div class="form-area">
        <form action="${root}/admin/zs/student/query" method="post">
          <div class="row">
            <div class="bold">用户名：</div>
            <div class="item"><input type="text" name="student_username" value="${param.student_username}"/></div>
            <div class="bold">身份证号：</div>
            <div class="item"><input type="text" name="student_id_code" value="${param.student_id_code}"/></div>
            <div><button class="btn-short" type="submit">查询</button></div>
          </div>
        </form>
      </div>
      <div class="fgx"></div>
      <div class="operation">
        <span class="text-blue">↓ 考生列表：</span>
        <span id="mess" class="text-red">${mess}</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th>
          <th>考生用户名</th>
          <th>考生姓名</th>
          <th>考生性别</th>
          <th>考生身份证号</th>
          <th>操作</th>
        </tr>
        <c:forEach var="student" items="${students}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td>${student.student_username}</td>
            <td>${student.student_name}</td>
            <td>${student.student_sex}</td>
            <td>${student.student_id_code}</td>
            <td>
              <a class="btn btn-short" href="${root}/admin/zs/student/password/reset?student_username=${student.student_username}">密码重置</a>
            </td>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</section>
<%@ include file="/includes/page-bottom.jsp" %>