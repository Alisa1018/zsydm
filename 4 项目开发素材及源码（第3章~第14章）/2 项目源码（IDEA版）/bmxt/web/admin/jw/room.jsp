<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">考场安排</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number lt 4}">
        <div class="info text-red">* 提示：当前处于${currentPhase.phase_name}，不能进行考场安排操作！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number ge 4}">
        <div class="operation">
          <span class="text-blue">↓ 考场教室分配：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/jw/room/arrange" method="post">
            <table class="data-table">
              <tr>
                <th>序号</th>
                <th>考场编号</th>
                <th>考场人数</th>
                <th>考场教室</th>
              </tr>
              <c:forEach var="location" items="${locations}" varStatus="status">
                <tr>
                  <td>${status.count}</td>
                  <td>${location.enroll_room_number}</td>
                  <td>${location.room_count}</td>
                  <td>
                    <input class="location" type="text" name="room_${location.enroll_room_number}"
                           value="${location.enroll_room_location}"
                      ${currentPhase.phase_number eq 4 ? '' : 'disabled'}/>
                  </td>
                </tr>
              </c:forEach>
              <c:if test="${(currentPhase.phase_number eq 4) and (locations.size() gt 0)}">
                <tr><td colspan="3"></td><td><button class="btn-long" type="submit">关联教室</button></td></tr>
              </c:if>
            </table>
          </form>
        </div>
      </c:if>
    </div>
  </div>
</section>
<c:if test="${currentPhase.phase_number lt 4}">
  <script>
    $(function () {
      let form = document.forms[0];
      $(form).submit(function (e) {
        $("#mess").empty();
        $("input.location").each(function (index, element) {
          if ($(element).val().trim().length == 0) {
            $("#mess").text(" * 考场" + $(element).attr("name") + "未关联教室，请输入！");
            $(element).focus();
            return false;
          }
        });
        if ($("#mess").text() != "") {
          return false;
        }
        return true;
      });
    });
  </script>
</c:if>
<%@ include file="/includes/page-bottom.jsp" %>