<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" import="java.util.UUID" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/student/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">在线报名</h1>
    <div id="right-area">
      <%@ include file="/student/includes/right-nav.jsp" %>
      <c:if test="${ (currentPhase.phase_number eq 2) or (currentPhase.phase_number eq 3 and sessionScope.paras.enroll_confirm ne 1) }">
        <div class="operation">
          <span class="text-blue">↓ ${empty sessionScope.paras.student_username ? '填写报名信息：' : '修改报名信息：'}</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/student/enroll/${empty sessionScope.paras.student_username ? 'add' : 'modify'}" method="post" ENCTYPE="multipart/form-data">
            <div class="row">
              <div class="label">报考专业：</div>
              <div class="item">
                <select name="major_name">
                  <c:forEach var="major" items="${majors}">
                    <option value="${major.major_name}" ${paras.major_name eq major.major_name ? 'selected' : ''} >${major.major_name}</option>
                  </c:forEach>
                </select>
              </div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">毕业院校：</div>
              <div class="item"><input type="text" name="enroll_school" value="${paras.enroll_school}"/></div>
              <div class="item hint">* 1~50位</div>
            </div>
            <div class="row">
              <div class="label">毕业年份：</div>
              <div class="item"><input type="text" name="enroll_graduate_year"
                                       value="${paras.enroll_graduate_year}"/></div>
              <div class="item hint">* 毕业年份为4位数字，示例：2023</div>
            </div>
            <div class="row">
              <div class="label">联系电话：</div>
              <div class="item"><input type="text" name="enroll_contact" value="${paras.enroll_contact}"/></div>
              <div class="item hint">* 请填写11位手机号码</div>
            </div>
            <div class="row">
              <div class="label">邮政编码：</div>
              <div class="item"><input type="text" name="enroll_zip_code" value="${paras.enroll_zip_code}"/>
              </div>
              <div class="item hint">* 6位数字</div>
            </div>
            <div class="row">
              <div class="label">联系地址：</div>
              <div class="item"><input type="text" name="enroll_address" value="${paras.enroll_address}"/></div>
              <div class="item hint">* 1~100位，用于邮寄录取通知书，务必填写准确</div>
            </div>
            <div class="row">
              <div class="label">联系人：</div>
              <div class="item"><input type="text" name="enroll_receiver" value="${paras.enroll_receiver}"/>
              </div>
              <div class="item hint">* 1~20位</div>
            </div>
            <div class="row">
              <div class="label">上传照片：</div>
              <div class="item"><input type="file" name="enroll_photo"/></div>
              <div class="item">
                <img id="photo" style="display:block;width: 100px;height:123px;border: 1px solid lightblue;"
                     src="${root}${empty sessionScope.paras.enroll_photo ? '/assets/imgs/photo.jpg' : sessionScope.paras.enroll_photo}?tm=${UUID.randomUUID()}"
                     alt="等待上传照片">
              </div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item info">
                <p>提示：</p>
                <p>1.电子照片为近期免冠证件照，能够清晰反映本人特征，红底、蓝底均可。</p>
                <p>2.照片格式为.jpg格式，宽高比约为13:16，大小为130×160像素左右。</p>
              </div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item">
                <button class="btn-long" type="submit">${empty sessionScope.paras.student_username? '提交报名' : '修改报名'}</button>
              </div>
            </div>
          </form>
        </div>
      </c:if>
      <c:if test="${(sessionScope.paras.enroll_confirm eq 1) ||
      (sessionScope.paras.enroll_confirm eq 0 and currentPhase.phase_number gt 3)}">
        <div class="operation">
          <span class="text-blue">↓ 报名信息：</span>
        </div>
        <table class="data-table table-bordered">
          <tr><th>用户信息字段</th><th colspan="2">值</th></tr>
          <tr>
            <td>用户名</td><td>${sessionScope.student.student_username}</td>
            <td rowspan="5" class="text-center">
              <img style="width: 100px;height:123px;border: 1px solid lightblue;"
                   src="${root}${sessionScope.paras.enroll_photo}?tm=${UUID.randomUUID()}">
            </td>
          </tr>
          <tr><td>姓名</td><td>${sessionScope.student.student_name}</td></tr>
          <tr><td>身份证号</td><td>${sessionScope.student.student_id_code}</td></tr>
          <tr><td>性别</td><td>${sessionScope.student.student_sex}</td></tr>
          <tr><td>民族</td><td>${sessionScope.student.student_nation}</td></tr>
        </table>
        <table class="data-table">
          <tr><th>报考信息字段</th><th colspan="2">值</th></tr>
          <tr><td>报考专业</td><td>${sessionScope.paras.major_name}</td></tr>
          <tr><td>毕业学校</td><td>${sessionScope.paras.enroll_school}</td></tr>
          <tr><td>毕业年份</td><td>${sessionScope.paras.enroll_graduate_year}</td></tr>
          <tr><td>联系电话</td><td>${sessionScope.paras.enroll_contact}</td></tr>
          <tr><td>邮政编码</td><td>${sessionScope.paras.enroll_zip_code}</td></tr>
          <tr><td>联系地址</td><td>${sessionScope.paras.enroll_address}</td></tr>
          <tr><td>联系人</td><td>${sessionScope.paras.enroll_receiver}</td></tr>
          <c:if test="${(sessionScope.paras.enroll_confirm eq 1)}">
            <tr><td>确认缴费状态</td><td>已确认缴费</td></tr>
            <tr><td>准考证号</td><td>${sessionScope.paras.enroll_exam_number}</td></tr>
            <tr><td>考场号</td><td>${sessionScope.paras.enroll_room_number}</td></tr>
            <tr><td>考场位置</td><td>${sessionScope.paras.enroll_room_location}</td></tr>
            <tr><td>座位号</td><td>${sessionScope.paras.enroll_seat_number}</td></tr>
          </c:if>
          <c:if test="${(sessionScope.paras.enroll_confirm eq 0)}">
            <tr><td>确认缴费状态</td><td class="text-red">您未在规定时间内确认缴费，视作放弃报考！</td></tr>
          </c:if>
        </table>
      </c:if>
      <c:if test="${empty sessionScope.paras.student_username and currentPhase.phase_number gt 3}">
        <div class="info text-red">* 提示：您未在规定时间内报名，视作放弃报考！</div>
      </c:if>
      
      
      
    </div>
  </div>
</section>
<c:if test="${ (currentPhase.phase_number eq 2) or (currentPhase.phase_number eq 3 and sessionScope.paras.enroll_confirm ne 1) }">
  <script type="text/javascript">
		$(function () {
			let form = document.forms[0];
			$(form).submit(function (e) {
				let enroll_school = form.enroll_school.value.trim();
				if (enroll_school.length < 1 || enroll_school.length > 50) {
					$("#mess").text(" * 毕业院校名称应为1~50位！");
					form.enroll_school.focus();
					return false;
				}
				if (!/^\d{4}$/.test(form.enroll_graduate_year.value.trim())) {
					$("#mess").text(" * 毕业年份应为4位数字！");
					form.enroll_graduate_year.focus();
					return false;
				}
				if (!/^\d{11}$/.test(form.enroll_contact.value.trim())) {
					$("#mess").text(" * 联系电话应为11位数字！");
					form.enroll_contact.focus();
					return false;
				}
				if (!/^\d{6}$/.test(form.enroll_zip_code.value.trim())) {
					$("#mess").text(" * 邮政编码应为6位数字！");
					form.enroll_zip_code.focus();
					return false;
				}
				let enroll_address = form.enroll_address.value.trim();
				if (enroll_address.length < 1 || enroll_address.length > 100) {
					$("#mess").text(" * 联系地址应为1~100位！！");
					form.enroll_address.focus();
					return false;
				}
				let enroll_receiver = form.enroll_receiver.value.trim();
				if (enroll_receiver.length < 1 || enroll_receiver.length > 20) {
					$("#mess").text(" * 联系人应为1~20位！");
					form.enroll_address.focus();
					return false;
				}
				<c:if test="${empty sessionScope.paras.get('student_username')}">
          if (form.enroll_photo.value.trim() == "") {
            $("#mess").text(" * 请先选择要上传的照片！");
            form.enroll_photo.focus();
            return false;
          }
				</c:if>
				return true;
			});
			
			let fileReader = new FileReader;
			form.enroll_photo.onchange = function () {
				let file = this.files[0];
        if(file.name.endsWith(".jpg") || file.name.endsWith(".JPG")) {
					fileReader.readAsDataURL(this.files[0]);
        } else {
					$("#mess").text(" * 上传的照片格式不正确！");
        }
			}

			fileReader.onloadend = function () {
				$("#photo").attr("src", this.result);
			}
			
		});
  </script>
</c:if>
<%@ include file="/includes/page-bottom.jsp" %>