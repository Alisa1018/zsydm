<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="cn.bmxt.util.DatetimeUtil" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/student/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">准考证打印</h1>
    <div id="right-area">
      <%@ include file="/student/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number ne 5}">
        <div class="info text-red">* 提示：当前处于${currentPhase.phase_name}，不能进行准考证打印操作！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number eq 5}">
        <div class="operation">
          <span class="text-blue">↓ 准考证打印：</span>
        </div>
        <c:if test="${empty enroll}">
          <div class="info text-red">* 提示：您未在规定时间内报名，不能进行准考证打印操作！</div>
        </c:if>
        <c:if test="${not empty enroll and enroll.enroll_confirm eq 0}">
          <div class="info text-red">* 提示：您未在规定时间内缴费确认，不能进行准考证打印操作！</div>
        </c:if>
        <c:if test="${not empty enroll and enroll.enroll_confirm eq 1}">
          <div class="print-info text-center bold" style="display:none;font-size:16px;height:50px;line-height:50px;">
              ${site.site_school}-${site.site_test_name}-准考证</div>
          
          
          <table class="data-table table-bordered">
            <tr>
              <th>姓名</th><td>${student.student_name}</td>
              <td rowspan="5" class="text-center">
                <img style="width: 100px;height:125px;border: 1px solid lightblue;" src="${root}${enroll.enroll_photo}?tm=${UUID.randomUUID()}">
              </td>
              <td rowspan="5" class="text-center">
                <img src="${root}/assets/qrcode/${enroll.enroll_exam_number}.png" />
              </td>
            </tr>
            <tr><th>性别</th><td>${student.student_sex}</td></tr>
            <tr><th>民族</th><td>${student.student_nation}</td></tr>
            <tr><th>身份证号</th><td>${student.student_id_code}</td></tr>
            <tr><th>报考院校</th><td>${site.site_school}</td></tr>
            
            <tr><th>报考专业</th><td>${enroll.major_name}</td><th>准考证号</th><td>${enroll.enroll_exam_number}</td></tr>
            <tr><th>考点地址</th><td>${site.site_location}</td><th>考场编号</th><td>${enroll.enroll_room_number}</td></tr>
            <tr><th>考场教室</th><td>${enroll.enroll_room_location}</td><th>座位号</th>
              <td colspan="3">${enroll.enroll_seat_number}</td></tr>
            
            <tr><td colspan="4" class="text-center bold">考试安排</td></tr>
            <tr><th>序号</th><th>考试科目</th><th>考试日期</th><th>考试时间</th></tr>
            <c:forEach var="course" items="${courses}" varStatus="status">
              <tr>
                <td>${status.count}</td>
                <td>${course.course_name}</td>
                <td>${DatetimeUtil.stamp2ds(course.course_start_timestamp, 'YYYY/MM/dd')}</td>
                <td>${DatetimeUtil.stamp2ds(course.course_start_timestamp, 'HH:mm')} - ${DatetimeUtil.stamp2ds(course.course_end_timestamp, 'HH:mm')}</td>
              </tr>
            </c:forEach>
          </table>
          <div class="print-info" style="display: none;">
            <br><p class="text-center bold">考试须知</p><br>
            <p>1、考生须凭准考证、身份证或公安户籍部门开具的贴有近期免冠照片的身份证明、护照等证件参加考试。</p>
            <p>2、考生必须按规定考试时间提前15分钟入场，入场时需要扫描准考证右上角的二维码进行考试签到，考试开始后，禁止入场。</p>
            <p>3、考生只准携带必要文具入场，如铅笔、黑色签字笔、橡皮。禁止携带任何书籍、笔记、资料、报刊、草
              稿纸以及各种无线通信工具、录放音机、电子设备等物品。</p>
            <p>4、考生答题前应在指定位置认真填写试卷中的姓名、准考证号等栏目；必须严格按照要求做答题目，书写部分一律使用黑色字迹签字笔。</p>
            <p>5、在考试结束前禁止提前退场。考场内必须严格遵守考场纪律，对于违反考场规定和不服从考试工作人员管理者，取消考试成绩并按相关规定处理。</p>
            <p>6、考试结束铃声响时，要立即停止答题，待监考员允许后方可离开考场。离开时不准携带试卷、草稿纸离场。</p><br>
          </div>
          <div class="form-area text-center">
            <div class="row">
              <div class="item">
                <button id="print" class="btn-long">准考证打印</button>
              </div>
            </div>
          </div>
        </c:if>
      </c:if>
    </div>
  </div>
</section>
<c:if test="${not empty enroll and enroll.enroll_confirm eq 1}">
  <script>
    $(function () {
      $("head").append(
        `<style media="print">
          #header,#footer,#left,h1,#right-nav,.operation,.form-area{
            display: none;
          }
          .print-info{
            display:block !important;
          }
           @page {
            size: landscape;
          }
        </style>`);
      $("#print").click(function (e) {
        window.print();
      });
    });
  </script>
</c:if>
<%@ include file="/includes/page-bottom.jsp" %>