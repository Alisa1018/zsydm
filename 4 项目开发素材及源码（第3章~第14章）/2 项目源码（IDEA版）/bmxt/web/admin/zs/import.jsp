<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">成绩与录取维护</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number ne 6}">
        <div class="info text-red">* 提示：当前处于${currentPhase.phase_name}，不能进行成绩及录取维护操作！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number eq 6}">
        <div class="operation">
          <span class="text-blue">↓ 上传并导入成绩与录取信息：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/zs/grade/import" method="post" ENCTYPE="multipart/form-data">
            <div class="row">
              <div class="label">文件：</div>
              <div class="item"><input type="file" name="file"/></div>
              <div class="item hint">* 仅支持上传xlsx格式文件，<a href="${root}/assets/upload/file/成绩样表.xlsx">下载样表</a></div>
            </div>
            <div class="row">
              <div class="label">样表示例：</div>
              <div class="item">
                <img style="width: 650px;" src="${root}/assets/imgs/grade_demo.jpg">
              </div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item">
                <button class="btn-long" type="submit">上传并导入</button>
              </div>
            </div>
          </form>
        </div>
      </c:if>
    </div>
  </div>
</section>
<script>
	$(function () {
		let form = document.forms[0];
		$(form).submit(function (e) {
			if (form.file.value.trim() == "") {
				$("#mess").text(" * 请先选择要上传的文件！");
				form.file.focus();
				return false;
			}
			return true;
		});
	});
</script>
<%@ include file="/includes/page-bottom.jsp" %>