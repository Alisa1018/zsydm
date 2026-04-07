<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.ArrayList"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:forEach begin="1" end="10" step="2" var="i"> ${i} </c:forEach>
<%
  ArrayList<String> words = new ArrayList<String>();
  words.add("爱国");
  words.add("敬业");
  words.add("诚信");
  words.add("友善");
  pageContext.setAttribute("words", words);
%>
<br><span>遍历列表中的数据：</span>
<c:forEach items="${words}" var="item" varStatus="status">
  ${item}${status.last ? "" : "，"}
</c:forEach>
<br><span>遍历分隔的字符串：</span>
<c:set var="epigram" value="better late than never" />
<c:forTokens items="${epigram}" delims=" " var="word" varStatus="status">
  ${status.count} : ${word}
</c:forTokens>