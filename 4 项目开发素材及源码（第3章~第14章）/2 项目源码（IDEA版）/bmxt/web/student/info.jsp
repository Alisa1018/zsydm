<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/student/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">个人信息维护</h1>
    <div id="right-area">
      <%@ include file="/student/includes/right-nav.jsp" %>
      <c:if test="${ (currentPhase.phase_number eq 2) or (currentPhase.phase_number eq 3 and (enroll eq null or enroll.enroll_confirm eq 0)) }">
        <div class="operation">
          <span class="text-blue">↓ 修改个人信息：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/student/info/modify" method="post">
            <div class="row">
              <div class="label">姓名：</div>
              <div class="item"><input type="text" name="student_name" value="${student.student_name}"/></div>
              <div class="item hint">* </div>
            </div>
            <div class="row">
              <div class="label">性别：</div>
              <div class="item">
                <div class="row">
                  <input type="radio" value="男" name="student_sex" ${student.student_sex eq '男' ? 'checked' : ''}><span>男</span>
                  <input type="radio" value="女" name="student_sex" ${student.student_sex eq '女' ? 'checked' : ''}><span>女</span>
                </div>
              </div>
            </div>
            <div class="row">
              <div class="label">身份证号：</div>
              <div class="item"><input type="text" name="student_id_code" value="${student.student_id_code}"/>
              </div>
              <div class="item hint">* </div>
            </div>
            <div class="row">
              <div class="label">民族：</div>
              <div class="item">
                <div class="row">
                  <select name="student_nation">
                    <option value="汉">汉</option>
                    <option value="其他" ${student.student_nation eq '其他' ? 'selected' : ''}>其他</option>
                  </select>
                </div>
              </div>
              <div class="item hint">* </div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item">
                <button class="btn-long" type="submit">修改</button>
              </div>
            </div>
          </form>
        </div>
      </c:if>
      <c:if test="${(currentPhase.phase_number gt 3) or (currentPhase.phase_number eq 3 and enroll.enroll_confirm eq 1)}">
        <div class="operation">
          <span class="text-blue">↓ 个人信息：</span>
        </div>
        <table class="data-table">
          <tr><th>字段</th><th>值</th></tr>
          <tr><td>用户名</td><td>${student.student_username}</td></tr>
          <tr><td>姓名</td><td>${student.student_name}</td></tr>
          <tr><td>性别</td><td>${student.student_sex}</td></tr>
          <tr><td>身份证号</td><td>${student.student_id_code}</td></tr>
          <tr><td>民族</td><td>${student.student_nation}</td></tr>
        </table>
      </c:if>
    </div>
  </div>
</section>
<c:if test="${ (currentPhase.phase_number eq 2) or (currentPhase.phase_number eq 3 and (enroll eq null or enroll.enroll_confirm eq 0)) }">
  <script type="text/javascript">
		$(function () {
			let form = document.forms[0];
			$(form).submit(function (e) {
				let student_name = form.student_name.value.trim();
				if (student_name.length < 1 || student_name.length > 20) {
					$("#mess").text(" * 姓名输入错误，应为1~20位！");
					form.student_name.focus();
					return false;
				}
				if (!/^\d{17}[0-9xX]$/.test(form.student_id_code.value.trim())) {
					$("#mess").text(" * 身份证号格式输入错误！");
					form.student_id_code.focus();
					return false;
				}
				return true;
			});
		});
  </script>
</c:if>
<%@ include file="/includes/page-bottom.jsp" %>