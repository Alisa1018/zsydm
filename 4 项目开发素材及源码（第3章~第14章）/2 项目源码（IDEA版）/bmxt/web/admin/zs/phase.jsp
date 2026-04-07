<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="cn.bmxt.util.DatetimeUtil" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">招考阶段设置</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 设置当前阶段：</span>
        <span class="text-red">${mess}</span>
      </div>
      <table class="data-table">
        <tr>
          <th>当前阶段</th>
          <th>阶段编号</th>
          <th>阶段名称</th>
          <th>阶段描述</th>
        </tr>
        <c:forEach var="phase" items="${phases}" varStatus="status">
          <tr class="${phase.phase_is_current eq 1 ? 'text-blue' : ''}">
            <td>
              <input type="radio" name="current" ${phase.phase_is_current eq 1 ? 'checked' : ''} value="${phase.phase_number}"/>
            </td>
            <td>${phase.phase_number}</td>
            <td>${phase.phase_name}</td>
            <td>${phase.phase_description}</td>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</section>
<script>
  $(function () {
	  $("input[name='current']:not(:checked)").click(function (e) {
		  location.href = "${root}/admin/zs/phase/set?phase_number=" + $(this).val();
		});
	});
</script>

<%@ include file="/includes/page-bottom.jsp" %>