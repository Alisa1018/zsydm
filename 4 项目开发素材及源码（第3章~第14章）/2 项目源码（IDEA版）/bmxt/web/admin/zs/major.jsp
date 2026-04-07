<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">招考专业管理</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number eq 1}">
        <div class="operation">
          <span class="text-blue">↓ 添加专业：</span>
          <span id="add_mess" class="text-red">${addMess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/zs/major/add" method="post">
            <div class="row">
              <div class="label">专业名称：</div>
              <div class="item"><input type="text" name="major_name" value="${param.major_name}"/></div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">计划招生数：</div>
              <div class="item"><input type="text" name="major_plan_number" value="${param.major_plan_number}"/></div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item">
                <button class="btn-long" type="submit">添加</button>
              </div>
            </div>
          </form>
        </div>
        <div class="fgx"></div>
      </c:if>
      <div class="operation">
        <span class="text-blue">↓ 专业列表：</span>
        <span id="mess" class="text-red">${mess}</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th>
          <th>专业名称</th>
          <th>计划招生数</th>
          <c:if test="${currentPhase.phase_number eq 1}">
            <th>操作</th>
          </c:if>
        </tr>
        <c:forEach var="major" items="${majors}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td>${major.major_name}</td>
            <td>${major.major_plan_number}</td>
            <c:if test="${currentPhase.phase_number eq 1}">
              <td>
                <a class="btn btn-short" href="${root}/admin/zs/major/delete?id=${major.id}">删除</a>
              </td>
            </c:if>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</section>
<script>
	$(function () {
		let form = document.forms[0];
		$(form).submit(function (e) {
			let major_name = form.major_name.value.trim();
			if (major_name.length < 1 || major_name.length > 50) {
				$("#add_mess").text(" * 专业名称为1~50位之间！");
				form.major_name.focus();
				return false;
			}
			if (!/^[1-9]\d{0,3}$/.test(form.major_plan_number.value.trim())){
				$("#add_mess").text(" * 计划招生数在1~9999之间！");
				form.major_plan_number.focus();
				return false;
      }
			return true;
		});
	});
</script>

<%@ include file="/includes/page-bottom.jsp" %>