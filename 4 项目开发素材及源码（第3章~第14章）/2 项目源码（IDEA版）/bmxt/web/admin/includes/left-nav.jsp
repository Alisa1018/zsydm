<%@ page language="java" pageEncoding="UTF-8" %>
<div id="left">
  <h1>功能导航</h1>
  <div id="left-area">
    <div id="left-nav">
      <ul>
        <li><a href="${root}/admin/common/status/show">系统状态</a></li>
        <c:if test="${admin.admin_group eq '系统管理员'}">
          <li><a href="${root}/admin/sys/user/list">管理员维护</a></li>
          <li><a href="${root}/admin/sys/site.jsp">站点信息管理</a></li>
          <li><a href="${root}/admin/sys/db.jsp">数据库维护</a></li>
        </c:if>
        <c:if test="${admin.admin_group eq '招生管理员'}">
          <li><a href="${root}/admin/zs/phase.jsp">招考阶段设置</a></li>
          <li><a href="${root}/admin/zs/doc/list">招考文件管理</a></li>
          <li><a href="${root}/admin/zs/major.jsp">招考专业管理</a></li>
          <li><a href="${root}/admin/zs/course.jsp">考试课程管理</a></li>
          <li><a href="${root}/admin/zs/student.jsp">考生密码重置</a></li>
        </c:if>
        <li><a href="${root}/admin/common/enroll/page">报名信息</a></li>
        <c:if test="${admin.admin_group eq '招生管理员'}">
          <li><a href="${root}/admin/zs/confirm.jsp">现场确认</a></li>
          <li><a href="${root}/admin/zs/import.jsp">成绩与录取维护</a></li>
        </c:if>
        <c:if test="${admin.admin_group eq '教务管理员'}">
          <li><a href="${root}/admin/jw/card/show">准考证号分配</a></li>
          <li><a href="${root}/admin/jw/room/show">考场安排</a></li>
          <li><a href="${root}/admin/jw/sign.jsp">入场签到</a></li>
        </c:if>
        <li><a href="${root}/admin/common/grade/page">成绩与录取查询</a></li>
        <li><a href="${root}/admin/common/log/list">我的登录历史</a></li>
        <li><a href="${root}/admin/common/password.jsp">修改密码</a></li>
      </ul>
    </div>
  </div>
</div>