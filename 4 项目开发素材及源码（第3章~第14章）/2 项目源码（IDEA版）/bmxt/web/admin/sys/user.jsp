<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">管理员维护</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 添加管理员：</span>
        <span id="add_mess" class="text-red">${addMess}</span>
      </div>
      <div class="form-area">
        <form action="${root}/admin/sys/user/add" method="post">
          <div class="row">
            <div class="label">用户名：</div>
            <div class="item"><input type="text" name="admin_username" value="${param.admin_username}" /></div>
            <div class="item hint">* 6~20位数字、字母或下划线的组合</div>
          </div>
          <div class="row">
            <div class="label">姓名：</div>
            <div class="item"><input type="text" name="admin_name" value="${param.admin_name}" /></div>
            <div class="item hint">* 1~20位</div>
          </div>
          <div class="row">
            <div class="label">初始密码：</div>
            <div class="item"><input type="password" name="admin_password"  value="${param.admin_password}"/></div>
            <div class="item hint">* 6~20位数字、字母或下划线的组合</div>
          </div>
          <div class="row">
            <div class="label">用户组：</div>
            <div class="item">
              <select name="admin_group">
                <option value="招生管理员">招生管理员</option>
                <option value="教务管理员" ${param.admin_group eq '教务管理员' ? 'selected' : ''}>教务管理员</option>
              </select>
            </div>
            <div class="item hint">*</div>
          </div>
          <div class="row">
            <div class="label"></div>
            <div class="item">
              <button class="btn-long" type="submit">添加</button>
              <button class="btn-long" type="reset">重置</button>
            </div>
          </div>
        </form>
      </div>
      <div class="fgx"></div>
      <div class="operation">
        <span class="text-blue">↓ 管理员列表：</span>
        <span id="mess" class="text-red">${mess}</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th>
          <th>用户名</th>
          <th>姓名</th>
          <th>用户组</th>
          <th>操作</th>
        </tr>
        <c:forEach var="admin" items="${users}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td>${admin.admin_username}</td>
            <td>${admin.admin_name}</td>
            <td>${admin.admin_group}</td>
            <td>
              <c:if test="${admin.admin_group ne '系统管理员'}">
                <a class="btn btn-short" href="${root}/admin/sys/user/delete?id=${admin.id}">删除</a>
                <a class="btn btn-short" href="${root}/admin/sys/user/password/reset?id=${admin.id}">密码重置</a>
              </c:if>
            </td>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</section>
<script type="text/javascript">
	$(function () {
		let form = document.forms[0];
		$(form).submit(function (e) {
			if (!/^\w{6,20}$/.test(form.admin_username.value.trim())) {
				$("#add_mess").text(" * 用户名输入错误，应为6~20位数字、字母或下划线的组合！");
				form.admin_username.focus();
				return false;
			}
			if (form.admin_name.value.trim().length < 1 || form.admin_name.value.trim().length > 20) {
				$("#add_mess").text(" * 姓名不正确，应为1~20位！");
				form.admin_name.focus();
				return false;
			}
			if (!/^\w{6,20}$/.test(form.admin_password.value.trim())) {
				$("#add_mess").text(" * 初始密码输入错误，应为6~20位数字、字母或下划线的组合！");
				form.admin_password.focus();
				return false;
			}
			return true;
		});
	});
</script>
<%@ include file="/includes/page-bottom.jsp" %>