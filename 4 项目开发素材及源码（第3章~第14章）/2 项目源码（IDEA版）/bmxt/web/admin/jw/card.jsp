<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ include file="/includes/page-head.jsp" %>
<section id="main">
  <%@ include file="/admin/includes/left-nav.jsp" %>
  <div id="right">
    <h1 id="nav-title">准考证号分配</h1>
    <div id="right-area">
      <%@ include file="/admin/includes/right-nav.jsp" %>
      <c:if test="${currentPhase.phase_number lt 4}">
        <div class="info text-red">* 提示：当前处于${currentPhase.phase_name}，不能进行准考证号分配操作！</div>
      </c:if>
      <c:if test="${currentPhase.phase_number eq 4}">
        <div class="operation">
          <span class="text-blue">↓ 编排准考证号：</span>
          <span id="mess" class="text-red">${mess}</span>
        </div>
        <div class="form-area">
          <form action="${root}/admin/jw/card/arrange" method="post">
            <div class="row">
              <div class="label">报考专业：</div>
              <div class="item">
                <select name="major_name">
                  <c:forEach var="major" items="${majors}">
                    <option value="${major.major_name}"
                      ${major.major_name eq paras.major_name ? 'selected' : ''} >${major.major_name}</option>
                  </c:forEach>
                </select>
              </div>
              <div class="item hint">*</div>
            </div>
            <div class="row">
              <div class="label">学校代码：</div>
              <div class="item"><input type="text" name="school_code" value="${paras.school_code}"/></div>
              <div class="item hint">* 5位数字，示例：13897</div>
            </div>
            <div class="row">
              <div class="label">年份代码：</div>
              <div class="item"><input type="text" name="year_code" value="${paras.year_code}"/></div>
              <div class="item hint">* 2位数字，示例：23</div>
            </div>
            <div class="row">
              <div class="label">专业代码：</div>
              <div class="item"><input type="text" name="major_code" value="${paras.major_code}"/></div>
              <div class="item hint">* 2位数字，示例：01</div>
            </div>
            <div class="row">
              <div class="label">起始考场编号：</div>
              <div class="item"><input type="text" name="room_start" value="${paras.room_start}"/></div>
              <div class="item hint">* 3位数字，示例：001</div>
            </div>
            <div class="row">
              <div class="label">每考场人数：</div>
              <div class="item"><input type="text" name="room_count" value="${paras.room_count}"/></div>
              <div class="item hint">* 1-99之间的数字</div>
            </div>
            <div class="row">
              <div class="label"></div>
              <div class="item">
                <button class="btn-long" type="submit">开始编排</button>
              </div>
            </div>
          </form>
        </div>
      </c:if>
      <c:if test="${currentPhase.phase_number ge 4}">
        <div class="operation">
          <span class="text-blue">↓ 当前编排情况：</span>
        </div>
        <table class="data-table">
          <tr>
            <th>序号</th>
            <th>专业名称</th>
            <th>确认缴费人数</th>
            <th>已编排准考证人数</th>
            <th>起止考场编号</th>
            <th>末尾考场人数</th>
          </tr>
          <c:forEach var="arrange" items="${arranges}" varStatus="status">
            <tr>
              <td>${status.count}</td>
              <td>${arrange.major_name}</td>
              <td>${arrange.confirm_count}</td>
              <td>${arrange.card_count}</td>
              <td>${arrange.room_start} - ${arrange.room_end}</td>
              <td>${arrange.last_room_count}</td>
            </tr>
          </c:forEach>
        </table>
      </c:if>
    </div>
  </div>
</section>
<c:if test="${currentPhase.phase_number eq 4}">
  <script>
    $(function () {
      let form = document.forms[0];
      $(form).submit(function (e) {
        if (!/^\d{5}$/.test(form.school_code.value.trim())){
          $("#mess").text(" * 学校代码为5位数字！");
          form.school_code.focus();
          return false;
        }
        if (!/^\d{2}$/.test(form.year_code.value.trim())){
          $("#mess").text(" * 年份代码为2位数字！");
          form.year_code.focus();
          return false;
        }
        if (!/^\d{2}$/.test(form.major_code.value.trim())){
          $("#mess").text(" * 专业代码为2位数字！");
          form.major_code.focus();
          return false;
        }
        if (!/^\d{3}$/.test(form.room_start.value.trim())){
          $("#mess").text(" * 起始考场编号为3位数字！");
          form.room_start.focus();
          return false;
        }
        if (!/^[1-9]\d?$/.test(form.room_count.value.trim())){
          $("#mess").text(" * 每考场人数为1-99之间的数字！");
          form.room_count.focus();
          return false;
        }
        
        return true;
      });
    });
  </script>
</c:if>
<%@ include file="/includes/page-bottom.jsp" %>