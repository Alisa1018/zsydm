<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="cn.bmxt.util.DatetimeUtil" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/student/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">招考信息查阅</h1>
    <div id="right-area">
      <%@ include file="/student/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 文件列表：</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th><th>文件</th><th>上传时间</th>
        </tr>
        <c:forEach var="doc" items="${docs}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td><a href="${root}${doc.doc_uri}" target="_blank">${doc.doc_name}</a></td>
            <td>${DatetimeUtil.stamp2ds(doc.doc_upload_timestamp)}</td>
          </tr>
        </c:forEach>
      </table>
      <div class="operation">
        <span class="text-blue">↓ 专业列表：</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th><th>专业名称</th><th>计划招生数</th>
        </tr>
        <c:forEach var="major" items="${majors}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td>${major.major_name}</td>
            <td>${major.major_plan_number}</td>
          </tr>
        </c:forEach>
      </table>
      <div class="operation">
        <span class="text-blue">↓ 考试课程列表：</span>
      </div>
      <table class="data-table">
        <tr>
          <th>序号</th><th>专业名称</th><th>课程名称</th><th>考试开始时间</th><th>考试结束时间</th>
        </tr>
        <c:forEach var="course" items="${courses}" varStatus="status">
          <tr>
            <td>${status.count}</td>
            <td>${course.major_name}</td>
            <td>${course.course_name}</td>
            <td>${DatetimeUtil.stamp2ds(course.course_start_timestamp)}</td>
            <td>${DatetimeUtil.stamp2ds(course.course_end_timestamp)}</td>
          </tr>
        </c:forEach>
      </table>
    </div>
  </div>
</section>
<%@ include file="/includes/page-bottom.jsp" %>