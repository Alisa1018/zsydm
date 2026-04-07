<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">报名信息</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <div class="operation">
        <span class="text-blue">↓ 查询报名信息：</span>
      </div>
      <div class="form-area">
        <form action="${root}/admin/common/enroll/page" method="post">
          <div class="row">
            <div class="bold">专业：</div>
            <div class="item">
              <select name="major_name">
                <option value=""></option>
                <c:forEach var="major" items="${majors}">
                  <option value="${major.major_name}" ${major.major_name eq param.major_name ? 'selected' : ''} >
                      ${major.major_name}</option>
                </c:forEach>
              </select>
            </div>
            <div class="bold">确认状态：</div>
            <div class="item">
              <select name="enroll_confirm">
                <option value="2"></option>
                <option value="0" ${param.enroll_confirm eq 0 ? 'selected' : ''}>未确认</option>
                <option value="1" ${param.enroll_confirm eq 1 ? 'selected' : ''}>已确认</option>
              </select>
            </div>
            <div>
              <button class="btn-short" type="submit">查询</button>
            </div>
          </div>
        </form>
      </div>
      
      <table class="data-table">
        <tr>
          <th>序号</th>
          <th>姓名</th>
          <th>身份证号</th>
          <th>专业</th>
          <th>确认状态</th>
          <th>准考证号</th>
          <th>考场</th>
        </tr>
        <c:forEach var="item" items="${pageData.items}" varStatus="status">
          <tr>
            <td>${(pageData.number-1) * pageData.size + status.count}</td>
            <td>${item.student_name}</td>
            <td>${item.student_id_code}</td>
            <td>${item.major_name}</td>
            <td>${item.enroll_confirm eq 1 ? "已确认" : "未确认"}</td>
            <td>${item.enroll_exam_number}</td>
            <td>${item.enroll_room_location}</td>
          </tr>
        </c:forEach>
      </table>
      <jsp:include page="/admin/includes/page-nav.jsp" />
      
    </div>
  </div>
</section>
<%@ include file="/includes/page-bottom.jsp" %>