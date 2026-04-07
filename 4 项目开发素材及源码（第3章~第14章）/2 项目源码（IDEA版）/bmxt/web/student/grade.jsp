<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/student/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">成绩与录取查询</h1>
    <div id="right-area">
      <%@ include file="/student/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number ne 6}">
        <div class="info text-red">* 提示：当前处于${currentPhase.phase_name}，不能进行成绩及录取查询操作！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number eq 6}">
        <div class="operation">
          <span class="text-blue">↓ 成绩与录取结果：</span>
        </div>
        <c:if test="${empty enroll}">
          <div class="info text-red">* 提示：您未在规定时间内报名，不能进行成绩及录取查询操作！</div>
        </c:if>
        <c:if test="${not empty enroll and enroll.enroll_confirm eq 0}">
          <div class="info text-red">* 提示：您未在规定时间内缴费确认，不能进行成绩及录取查询操作！</div>
        </c:if>
        <c:if test="${not empty enroll and enroll.enroll_confirm ne 0}">
          <c:if test="${empty grade}">
            <div class="info text-red">* 提示：成绩与录取信息尚未发布，请您耐心等待！</div>
          </c:if>
          <c:if test="${not empty grade}">
            <div class="info">
              您的总成绩为 <span class="text-red bold">${grade.grade_total}</span> 分，
              <c:if test="${not empty grade.grade_note}">${grade.grade_note}，</c:if>
              <c:if test="${grade.enroll_note eq '录取'}">恭喜您被我校
                <span class="text-red bold"> ${grade.major_name} </span>
                专业录取，录取通知书将通过邮寄方式送达！</c:if>
              <c:if test="${grade.enroll_note eq '未录取'}">很遗憾，您未被我校录取！</c:if>
            </div>
          </c:if>
        </c:if>
      </c:if>
    </div>
  </div>
</section>
<%@ include file="/includes/page-bottom.jsp" %>