<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  pageContext.setAttribute("pageInfo", "page作用域的数据");
  request.setAttribute("requestInfo", "request作用域中的数据");
  session.setAttribute("sessionInfo", "session作用域中的数据");
  application.setAttribute("applicationInfo", "application作用域中的数据");
%>
<p>在scope_head.jsp页面分别输出在四个作用域中存储的数据：</p>
<p>1.pageInfo = <%= pageContext.getAttribute("pageInfo") %></p>
<p>2.requestInfo = <%= request.getAttribute("requestInfo") %></p>
<p>3.sessionInfo = <%= session.getAttribute("sessionInfo") %></p>
<p>4.applicationInfo = <%= application.getAttribute("applicationInfo") %></p>
<jsp:forward page="scope_index.jsp"></jsp:forward>
