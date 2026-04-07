<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.ArrayList" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:url value="/el/paras.jsp" var="parasUrl" scope="request">
  <c:param name="user" value="student"/>
  <c:param name="hobby" value="reading"/>
  <c:param name="hobby" value="drawing"/>
</c:url>

<c:url value="/el/paras.jsp">
  <c:param name="user" value="student"/>
  <c:param name="hobby" value="reading"/>
  <c:param name="hobby" value="drawing"/>
</c:url>
