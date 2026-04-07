<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <div id="left">
    <h1>注册说明</h1>
    <div id="left-area">
      <div class="info">
        <p>1.本页面用于考生注册。</p>
        <p>2.请牢记您注册时填写的用户名和密码。</p>
        <p>3.如果忘记了用户名或者密码，请及时联系招生单位。</p>
      </div>
    </div>
  </div>
  <div id="right">
    <h1 id="nav-title">用户注册</h1>
    <div id="right-area">
      <c:if test="${currentPhase.phase_number eq 1}">
        <div class="info text-red">* 提示：暂未开放考生注册，请耐心等待！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number eq 2 or currentPhase.phase_number eq 3}">
        <div class="operation">
          <span class="text-blue">↓ 新用户注册：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/register" method="post">
            <div class="row">
              <div class="label">用户名：</div>
              <div class="item"><input type="text" name="student_username" value="${param.student_username}"/>
              </div>
              <div class="item hint">* 用户名为6~20位数字、字母或下划线的组合</div>
            </div>
            <div class="row">
              <div class="label">密码：</div>
              <div class="item"><input type="password" name="student_password"
                                       value="${param.student_password}"/>
              </div>
              <div class="item hint">* 密码为6~20位数字、字母或下划线的组合</div>
            </div>
            <div class="row">
              <div class="label">姓名：</div>
              <div class="item"><input type="text" name="student_name" value="${param.student_name}"/></div>
              <div class="item hint">* 姓名为1~20位</div>
            </div>
            <div class="row">
              <div class="label">性别：</div>
              <div class="item">
                <div class="row">
                  <input type="radio" value="男" name="student_sex" ${empty param.student_sex or param.student_sex eq '男'  ? 'checked' : ''}><span>男</span>
                  <input type="radio" value="女" name="student_sex" ${param.student_sex eq '女' ? 'checked' : ''}><span>女</span>
                </div>
              </div>
            </div>
            <div class="row">
              <div class="label">身份证号：</div>
              <div class="item"><input type="text" name="student_id_code" value="${param.student_id_code}"/>
              </div>
              <div class="item hint">* 身份证号为18位</div>
            </div>
            <div class="row">
              <div class="label">民族：</div>
              <div class="item">
                <div class="row">
                  <select name="student_nation">
                    <option value="汉">汉</option>
                    <option value="其他" ${param.student_nation eq '其他' ? 'selected' : ''}>其他</option>
                  </select>
                </div>
              </div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">验证码：</div>
              <div class="item">
                <div class="row">
                  <input type="text" name="code" class="width-half" value="${param.code}"/>
                  <img src="${root}/includes/code.jsp"
                       onclick="this.src='${root}/includes/code.jsp?tm='+ Math.random();"/>
                </div>
              </div>
              <div class="item hint">* 看不清？点击验证码图片可更换</div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item">
                <button class="btn-long" type="submit">注册</button>
                <button class="btn-long" type="reset">重置</button>
              </div>
              <div class="item hint">* 已有账号，<a href="${root}/index.jsp">点此登录</a></div>
            </div>
          </form>
        </div>
      </c:if>
      <c:if test="${currentPhase.phase_number gt 3}">
        <div class="info">
          <span class="text-red">* 提示：考试注册功能已关闭，如果您已有账号，请去登录！</span>
          <a href="${root}/index.jsp">点此登录</a>
        </div>
      </c:if>
    </div>
  </div>
</section>
<c:if test="${currentPhase.phase_number eq 2 or currentPhase.phase_number eq 3}">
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
				if (!/^\d{4}$/.test(form.code.value.trim())) {
					$("#mess").text(" * 验证码输入错误，应为4位数字！");
					form.code.focus();
					return false;
				}
				return true;
			});
		});
  </script>
</c:if>
<%@ include file="/includes/page-bottom.jsp" %>