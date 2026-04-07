<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<p>在scope_index.jsp页面中输出在四个作用域中存储的数据：</p>
<p>1.pageInfo = <%= pageContext.getAttribute("pageInfo") %></p>
<p>2.requestInfo = <%= request.getAttribute("requestInfo") %></p>
<p>3.sessionInfo = <%= session.getAttribute("sessionInfo") %></p>
<p>4.applicationInfo = <%= application.getAttribute("applicationInfo") %></p>
