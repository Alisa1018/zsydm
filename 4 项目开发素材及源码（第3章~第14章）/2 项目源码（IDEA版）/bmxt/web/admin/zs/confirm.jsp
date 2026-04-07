<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">现场确认</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number ne 3}">
        <div class="info text-red">* 提示：当前处于${currentPhase.phase_name}，不能进行现场确认操作！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number eq 3}">
        <div class="operation">
          <span class="text-blue">↓ 查询考生报考信息：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/zs/enroll/find" method="post">
            <div class="row">
              <div class="bold">身份证号：</div>
              <div class="item">
                <input type="text" name="student_id_code" value="${param.student_id_code}">
              </div>
              <div>
                <button class="btn-short" type="submit">查询</button>
              </div>
            </div>
          </form>
        </div>
        <c:if test="${not empty student and not empty enroll}">
          <div class="print-info text-center bold"
               style="display:none;font-size:16px;height:50px;line-height:50px;">
              ${site.site_school}-${site.site_test_name}-报名信息表
          </div>
          <table class="data-table">
            <tr>
              <th>报考专业</th>
              <td>${enroll.major_name}</td>
              <th>姓名</th>
              <td>${student.student_name}</td>
              <td rowspan="5" class="text-center">
                <img style="width: 100px;height:123px;border: 1px solid lightblue;"
                     src="${root}${enroll.enroll_photo}?tm=${UUID.randomUUID()}">
              </td>
            </tr>
            <tr>
              <th>毕业学校</th>
              <td>${enroll.enroll_school}</td>
              <th>身份证号</th>
              <td>${student.student_id_code}</td>
            </tr>
            <tr>
              <th>毕业年份</th>
              <td>${enroll.enroll_graduate_year}</td>
              <th>性别</th>
              <td>${student.student_sex}</td>
            </tr>
            <tr>
              <th>邮政编码</th>
              <td>${enroll.enroll_zip_code}</td>
              <th>民族</th>
              <td>${student.student_nation}</td>
            </tr>
            <tr>
              <th>联系人</th>
              <td>${enroll.enroll_receiver}</td>
              <th>联系电话</th>
              <td>${enroll.enroll_contact}</td>
            </tr>
            <tr>
              <th>联系地址</th>
              <td colspan="4">${enroll.enroll_address}</td>
            </tr>
          </table>
          <div class="print-info" style="display: none;">
            <br>
            <p>声明：本报名表所有信息准确无误，照片真实有效，若有虚假，所产生的后果将由本人承担。</p>
            <br>
            <br>
            <p class="text-right">报名人（签名）：_______________________</p><br>
            <br>
            <p class="text-right">___________年___________月___________日</p>
          </div>
          <c:if test="${enroll.enroll_confirm eq 0}">
            <div class="form-area text-center">
              <div class="row">
                <div class="item">
                  <a class="btn-long"
                     href="${root}/admin/zs/enroll/confirm?id=${enroll.id}
                     &student_username=${student.student_username}">信息确认</a>
                </div>
                <div class="item">
                  <button id="print" class="btn-long">报名表打印</button>
                </div>
              </div>
            </div>
          </c:if>
        </c:if>
      </c:if>
    </div>
  </div>
</section>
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
<%@ include file="/includes/page-bottom.jsp" %>