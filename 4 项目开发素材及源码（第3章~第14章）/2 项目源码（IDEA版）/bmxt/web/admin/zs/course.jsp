<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="cn.bmxt.util.DatetimeUtil" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">考试课程管理</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number eq 1}">
        <div class="operation">
          <span class="text-blue">↓ 添加考试课程：</span>
          <span id="add_mess" class="text-red">${addMess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/zs/course/add" method="post">
            <div class="row">
              <div class="label">课程名称：</div>
              <div class="item"><input type="text" name="course_name" value="${param.course_name}"/></div>
              <div class="item hint">* 1~50位</div>
            </div>
            <div class="row">
              <div class="label">隶属专业：</div>
              <div class="item">
                <select name="major_name">
                  <c:forEach var="major" items="${majors}">
                    <option value="${major.major_name}" ${param.major_name eq major.major_name ? 'selected' : ''} >
                        ${major.major_name}</option>
                  </c:forEach>
                </select>
              </div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">考试开始时间：</div>
              <div class="item"><input type="text" name="course_start_timestamp" value="${param.course_start_timestamp}"/></div>
              <div class="item hint">* 时间格式示例：2023/12/24 09:00:00</div>
            </div>
            <div class="row">
              <div class="label">考试结束时间：</div>
              <div class="item"><input type="text" name="course_end_timestamp" value="${param.course_end_timestamp}"/></div>
              <div class="item hint">* 时间格式示例：2023/12/24 10:30:00</div>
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
        <span class="text-blue">↓ 考试课程列表：</span>
        <span id="mess" class="text-red">${mess}</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th>
          <th>专业名称</th>
          <th>课程名称</th>
          <th>考试开始时间</th>
          <th>考试结束时间</th>
          <c:if test="${currentPhase.phase_number eq 1}">
            <th>操作</th>
          </c:if>
        </tr>
        <c:forEach var="course" items="${courses}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td>${course.major_name}</td>
            <td>${course.course_name}</td>
            <td>${DatetimeUtil.stamp2ds(course.course_start_timestamp)}</td>
            <td>${DatetimeUtil.stamp2ds(course.course_end_timestamp)}</td>
            <c:if test="${currentPhase.phase_number eq 1}">
              <td>
                <a class="btn btn-short" href="${root}/admin/zs/course/delete?id=${course.id}">删除</a>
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
			let course_name = form.course_name.value.trim();
			if (course_name.length < 1 || course_name.length > 50) {
				$("#add_mess").text(" * 课程名称为1~50位之间！");
				form.course_name.focus();
				return false;
			}
			let course_start_timestamp = form.course_start_timestamp.value.trim();
			if (!/^\d{4}\/\d{2}\/\d{2} \d{2}:\d{2}:\d{2}$/.test(course_start_timestamp)){
				$("#add_mess").text(" * 考试开始时间格式不正确！");
				form.course_start_timestamp.focus();
				return false;
      }
			let course_end_timestamp = form.course_end_timestamp.value.trim();
			if (!/^\d{4}\/\d{2}\/\d{2} \d{2}:\d{2}:\d{2}$/.test(course_end_timestamp)){
				$("#add_mess").text(" * 考试结束时间格式不正确！");
				form.course_end_timestamp.focus();
				return false;
			}
			
			return true;
		});

	});
</script>

<%@ include file="/includes/page-bottom.jsp" %>