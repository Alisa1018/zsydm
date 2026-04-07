<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
  pageContext.setAttribute("pageInfo", "业精于勤");
  request.setAttribute("requestInfo", "荒于嬉");
  session.setAttribute("info", "行成于思");
  application.setAttribute("info", "毁于随");
%>
<span>1.${pageScope.pageInfo}</span>
<span>2.${requestScope.requestInfo}</span>
<span>3.${sessionScope.info}</span>
<span>4.${applicationScope.info}</span>
<span>5.${info}</span>