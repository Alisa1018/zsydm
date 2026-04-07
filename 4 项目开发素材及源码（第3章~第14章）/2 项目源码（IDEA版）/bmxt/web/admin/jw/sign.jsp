<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"  import="cn.bmxt.util.DatetimeUtil" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">入场签到</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number ne 5}">
        <div class="info text-red">* 提示：当前处于${currentPhase.phase_name}，不能进行入场签到！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number eq 5}">
        <div class="operation">
          <span class="text-blue">↓ 查询考生报考信息：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/jw/enroll/sign" method="post">
            <div class="row">
              <div class="bold">准考证号（扫码或输入）：</div>
              <div class="item"><input type="text" name="enroll_exam_number" value="${param.enroll_exam_number}"></div>
              <div><button class="btn-short" type="submit">签到</button></div>
            </div>
          </form>
        </div>
        <c:if test="${not empty student and not empty enroll}">
          <table class="data-table table-bordered">
            <tr>
              <th>姓名</th><td>${student.student_name}</td>
              <td colspan="2" rowspan="5" class="text-center">
                <img style="width: 100px;height:125px;border: 1px solid lightblue;" src="${root}${enroll.enroll_photo}?tm=${UUID.randomUUID()}">
              </td>
            </tr>
            <tr><th>性别</th><td>${student.student_sex}</td></tr>
            <tr><th>民族</th><td>${student.student_nation}</td></tr>
            <tr><th>身份证号</th><td>${student.student_id_code}</td></tr>
            <tr><th>报考院校</th><td>${site.site_school}</td></tr>
            <tr><th>报考专业</th><td>${enroll.major_name}</td><th>准考证号</th><td>${enroll.enroll_exam_number}</td></tr>
            <tr><th>考点地址</th><td>${site.site_location}</td><th>考场编号</th><td>${enroll.enroll_room_number}</td></tr>
            <tr><th>考场教室</th><td>${enroll.enroll_room_location}</td><th>座位号</th><td colspan="3">${enroll.enroll_seat_number}</td></tr>
            <tr><th>签到时间</th><td colspan="3">${DatetimeUtil.stamp2ds(enroll.enroll_sign_timestamp)}</td></tr>
          </table>
        </c:if>
      </c:if>
    </div>
  </div>
</section>
<%@ include file="/includes/page-bottom.jsp" %>