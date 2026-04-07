<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">站点信息管理</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number eq 1}">
        <div class="operation">
          <span class="text-blue">↓ 修改站点信息：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/sys/site/modify" method="post">
            <div class="row">
              <div class="label">学校名称：</div>
              <div class="item"><input class="text-100" type="text" name="site_school" value="${site.site_school}"/>
              </div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">站点名称：</div>
              <div class="item"><input class="text-100" type="text" name="site_name" value="${site.site_name}"/></div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">考试名称：</div>
              <div class="item"><input class="text-100" type="text" name="site_test_name"
                                       value="${site.site_test_name}"/></div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">地址：</div>
              <div class="item"><input class="text-100" type="text" name="site_location" value="${site.site_location}"/>
              </div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">邮编：</div>
              <div class="item"><input type="text" name="site_zip_code" value="${site.site_zip_code}"/></div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">联系电话：</div>
              <div class="item"><input type="text" name="site_contact" value="${site.site_contact}"/></div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">版权信息：</div>
              <div class="item"><input class="text-100" type="text" name="site_copy" value="${site.site_copy}"/></div>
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
      </c:if>
      <c:if test="${currentPhase.phase_number ne 1}">
        <div class="operation">
          <span class="text-blue">↓ 站点信息：</span>
        </div>
        <table class="data-table">
          <tr>
            <th>字段</th>
            <th>值</th>
          </tr>
          <tr>
            <td>学校名称</td>
            <td>${site.site_school}</td>
          </tr>
          <tr>
            <td>站点名称</td>
            <td>${site.site_name}</td>
          </tr>
          <tr>
            <td>考试名称</td>
            <td>${site.site_test_name}</td>
          </tr>
          <tr>
            <td>地址</td>
            <td>${site.site_location}</td>
          </tr>
          <tr>
            <td>邮编</td>
            <td>${site.site_zip_code}</td>
          </tr>
          <tr>
            <td>联系电话</td>
            <td>${site.site_contact}</td>
          </tr>
          <tr>
            <td>版权信息</td>
            <td>${site.site_copy}</td>
          </tr>
        </table>
      </c:if>
    </div>
  </div>

</section>

<c:if test="${currentPhase.phase_number eq 1}">
  <script type="text/javascript">
		$(function () {
			let form = document.forms[0];
			$(form).submit(function (e) {
				$("#mess").empty();
				$("input.text-100").each(function (index, element) {
					if ($(element).val().trim().length < 1 || $(element).val().trim().length > 100) {
						$("#mess").text(" * " + $(element).parent("div.item").prev("div.label").text() + "错误，应为1-100位！");
						$(element).focus();
						return false;
					}
				});
				if ($("#mess").text() != "") {
					return false;
				}
				if (!/^\d{6}$/.test(form.site_zip_code.value.trim())) {
					$("#mess").text(" * 邮编错误，应为6位数字！");
					form.site_zip_code.focus();
					return false;
				}
				if (form.site_contact.value.trim().length < 1 || form.site_contact.value.trim().length > 40) {
					$("#mess").text(" * 联系方式应为1-40位！");
					form.site_contact.focus();
					return false;
				}
				return true;
			});
		});
  </script>
</c:if>
<%@ include file="/includes/page-bottom.jsp" %>