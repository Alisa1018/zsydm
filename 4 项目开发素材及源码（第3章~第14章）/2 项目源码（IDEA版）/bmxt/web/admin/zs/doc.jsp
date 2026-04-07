<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="cn.bmxt.util.DatetimeUtil" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">招考文件管理</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number eq 1}">
        <div class="operation">
          <span class="text-blue">↓ 上传招考文件：</span>
          <span id="upload_mess" class="text-red">${uploadMess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/zs/doc/upload" method="post" ENCTYPE="multipart/form-data">
            <div class="row">
              <div class="label">文件：</div>
              <div class="item"><input type="file" name="file"/></div>
              <div class="item hint">* 仅支持上传pdf格式文件</div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item">
                <button class="btn-long" type="submit">上传</button>
              </div>
            </div>
          </form>
        </div>
        <div class="fgx"></div>
      </c:if>
      <div class="operation">
        <span class="text-blue">↓ 文件列表：</span>
        <span id="mess" class="text-red">${mess}</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th>
          <th>文件</th>
          <th>上传时间</th>
          <c:if test="${currentPhase.phase_number eq 1}">
            <th>操作</th>
          </c:if>
        </tr>
        <c:forEach var="doc" items="${docs}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td><a href="${root}${doc.doc_uri}" target="_blank">${doc.doc_name}</a></td>
            <td>${DatetimeUtil.stamp2ds(doc.doc_upload_timestamp)}</td>
            <c:if test="${currentPhase.phase_number eq 1}">
              <td>
                <a class="btn btn-short" href="${root}${doc.doc_uri}" download="${doc.doc_name}">下载</a>
                <a class="btn btn-short" href="${root}/admin/zs/doc/delete?id=${doc.id}">删除</a>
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
			if (form.file.value.trim() == "") {
				$("#upload_mess").text(" * 请先选择要上传的文件！");
				form.file.focus();
				return false;
			}
			return true;
		});
	});
</script>

<%@ include file="/includes/page-bottom.jsp" %>