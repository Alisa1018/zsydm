<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">数据库维护</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 数据库备份：</span>
        <span class="text-red">${mess}</span>
      </div>
      <div class="form-area">
        <div class="row">
          <div class="item">
            <a class="btn-long" href="${root}/admin/sys/db/backup">开始备份</a>
            <c:if test="${not empty downloadUri}"><a class="btn-long" href="${root}${downloadUri}">下载备份文件</a></c:if>
          </div>
        </div>
      </div>
      <div class="fgx"></div>
      <div class="operation">
        <span class="text-blue">↓ 数据库恢复：</span>
        <span id="recovery_mess" class="text-red">${recoveryMess}</span>
      </div>
      <div class="form-area">
        <form action="${root}/admin/sys/db/recovery" method="post" ENCTYPE="multipart/form-data">
          <div class="row">
            <div class="label">备份文件：</div>
            <div class="item"><input type="file" name="file"/></div>
            <div class="item hint">* 请上传备份时保存的.sql格式文件</div>
          </div>
          <div class="row">
            <div class="label"></div>
            <div class="item">
              <button class="btn-long" type="submit">确认恢复</button>
            </div>
          </div>
        </form>
      </div>
    </div>
  </div>
</section>
<script>
	$(function () {
		let form = document.forms[0];
		$(form).submit(function (e) {
			if (form.file.value.trim() == "") {
				$("#recovery_mess").text(" * 请先选择要上传的文件！");
				form.file.focus();
				return false;
			}
			return true;
		});
	});
</script>
<%@ include file="/includes/page-bottom.jsp" %>