<%@ page language="java" pageEncoding="UTF-8"%>
<div id="right-nav">
	<ul>
		<li><a href="${root}/student/logout">注销登录</a></li>
		<li><a href="${root}/student/password.jsp">修改密码</a></li>
		<li><a href="${root}/student/log/list">我的登录历史</a></li>
		<li>欢迎您：${student.student_name}</li>
	</ul>
</div>