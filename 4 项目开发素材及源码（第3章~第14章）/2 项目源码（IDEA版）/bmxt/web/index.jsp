<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <div id="left">
    <h1>登录说明</h1>
    <div id="left-area">
      <div class="info">
        <p>1.本页面用于考生登录。</p>
        <p>2.如无账号，请先注册。</p>
        <p>3.如果忘记了用户名或者密码，请及时联系学校。</p>
      </div>
    </div>
  </div>
  <div id="right">
    <h1 id="nav-title">考生登录</h1>
    <div id="right-area">
      <div class="operation">
        <span class="text-blue">↓ 考生登录：</span>
        <span id="mess" class="text-red">${mess}</span>
      </div>
      <div class="form-area">
        <form action="${root}/login" method="post">
          <div class="row">
            <div class="label">用户名：</div>
            <div class="item"><input type="text" name="student_username" value="${param.student_username}" /></div>
            <div class="item hint">*</div>
          </div>
          <div class="row">
            <div class="label">密码：</div>
            <div class="item"><input type="password" name="student_password" value="${param.student_password}"/></div>
            <div class="item hint">*</div>
          </div>
          <div class="row">
            <div class="label">验证码：</div>
            <div class="item">
              <div class="row">
                <input type="text" name="code" class="width-half" value="${param.code}"/>
                <img src="${root}/includes/code.jsp" onclick="this.src='${root}/includes/code.jsp?tm='+ Math.random();"/>
              </div>
            </div>
            <div class="item hint">* 看不清？点击验证码图片可更换</div>
          </div>
          <div class="row">
            <div class="label"></div>
            <div class="item">
              <button class="btn-long" type="submit">登录系统</button>
              <button class="btn-long" type="reset">重置</button>
            </div>
            <div class="item hint">* 没有账号？<a href="${root}/register.jsp">点此注册</a></div>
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
			if (!/^\w{6,20}$/.test(form.student_username.value.trim())) {
				$("#mess").text(" * 用户名输入错误，应为6~20位数字、字母或下划线的组合！");
				form.student_username.focus();
				return false;
			}
			if (!/^\w{6,20}$/.test(form.student_password.value.trim())) {
				$("#mess").text(" * 密码输入错误，应为6~20位数字、字母或下划线的组合！");
				form.student_password.focus();
				return false;
			}
			if (!/^\d{4}$/.test(form.code.value.trim())) {
				$("#mess").text(" * 验证码输入错误，应为4位数字！");
				form.code.focus();
				return false;
			}
			return true;
		});
	});
</script>
<%@ include file="/includes/page-bottom.jsp" %>