<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/student/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">修改密码</h1>
    <div id="right-area">
      <%@ include file="/student/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 修改个人密码：</span>
        <span id="mess" class="text-red">${mess}</span>
      </div>
      <div class="form-area">
        <form action="${root}/student/password/modify" method="post">
          <div class="row">
            <div class="label">旧密码：</div>
            <div class="item"><input type="password" name="student_password" value="${param.student_password}" /></div>
            <div class="item hint">*</div>
          </div>
          <div class="row">
            <div class="label">新密码：</div>
            <div class="item"><input type="password" name="new_password" value="${param.new_password}" /></div>
            <div class="item hint">*</div>
          </div>
          <div class="row">
            <div class="label">确认新密码：</div>
            <div class="item"><input type="password" name="confirm_password"  value="${param.confirm_password}"/></div>
            <div class="item hint">*</div>
          </div>
          <div class="row">
            <div class="label"></div>
            <div class="item">
              <button class="btn-long" type="submit">修改</button>
              <button class="btn-long" type="reset">重置</button>
            </div>
          </div>
        </form>
      </div>
    </div>
  </div>
</section>
<script type="text/javascript">
	$(function () {
		let form = document.forms[0];
		$(form).submit(function (e) {
			if (!/^\w{6,20}$/.test(form.student_password.value.trim())) {
				$("#mess").text(" * 旧密码输入错误，应为6~20位数字、字母或下划线的组合！");
				form.student_password.focus();
				return false;
			}
			if (!/^\w{6,20}$/.test(form.new_password.value.trim())) {
				$("#mess").text(" * 新密码输入错误，应为6~20位数字、字母或下划线的组合！");
				form.new_password.focus();
				return false;
			}
			if(form.new_password.value.trim() != form.confirm_password.value.trim()) {
				$("#mess").text(" * 两次输入的密码不一致，请重输！");
				form.confirm_password.focus();
				return false;
      }
			return true;
		});
	});
</script>
<%@ include file="/includes/page-bottom.jsp" %>