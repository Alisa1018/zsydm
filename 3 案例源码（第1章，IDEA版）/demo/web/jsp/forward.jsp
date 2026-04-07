<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  String uri = "target.jsp";
  request.setAttribute("motto", "国泰民安须思危");
%>
<jsp:forward page="<%= uri %>"></jsp:forward>
<% request.setAttribute("motto", "富国强兵防未然"); %>