<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="condition" value="勤学苦练" />
<c:if test="${condition eq '勤学苦练'}">
  <p>只有${condition}，方能旗开得胜</p>
</c:if>
<c:set var="grade" value="<%= (int)(1 + Math.random()*100) %>" />
<p>本次测验，您的成绩为${grade}分：</p>
<c:choose>
  <c:when test="${grade ge 80}"> <p>优秀：戒骄戒躁，力求精益求精</p> </c:when>
  <c:when test="${grade ge 60}"> <p>良好：分秒必争，定能突飞猛进</p> </c:when>
  <c:otherwise> <p>不及格：重振旗鼓，终将百炼成钢</p> </c:otherwise>
</c:choose>