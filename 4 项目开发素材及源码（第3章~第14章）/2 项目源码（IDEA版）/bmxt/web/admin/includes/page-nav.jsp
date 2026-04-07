<%@ page language="java" pageEncoding="UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="numberPara" value="${empty param.number ? 'number=1' : 'number='.concat(param.number)}"></c:set>
<c:set var="sizePara" value="${empty param.get('size') ? 'size=10' : 'size='.concat(param.get('size'))}"></c:set>

<c:set var="queryParas" value=""></c:set>
<c:forEach var="para" items="${param}">
  <c:if test="${para.key ne 'number' and para.key ne 'size'}">
    <c:set var="queryParas" value="${queryParas.concat('&').concat(para.key).concat('=').concat(para.value)}"></c:set>
  </c:if>
</c:forEach>


<div class="page-nav">
  <input type="text" value="${pageData.size}" class="text-center text-red" style="width: 30px;"/> 条/页
  共 <span>${pageData.total}</span> 条
  当前第 <span>${pageData.number}</span> 页
  
  <a href="?number=1&${sizePara}${queryParas}"> 首页 </a>
  <a href="?number=${pageData.prev}&${sizePara}${queryParas}"> 上一页 </a>
  <a href="?number=${pageData.next}&${sizePara}${queryParas}"> 下一页 </a>
  <a href="?number=${pageData.pages}&${sizePara}${queryParas}"> 尾页 </a>
  
  跳转至第
  <select class="text-red">
    <c:forEach var="index" begin="1" end="${pageData.pages}">
      <option value="${index}" ${index eq pageData.number ? 'selected' : ''}> ${index} / ${pageData.pages} </option>
    </c:forEach>
  </select>
  页
</div>
<script type="text/javascript">
	$(function () {
		$(".page-nav select").change(function (e) {
			location.href = "?number=" + $(this).val() + "&${sizePara}${queryParas}";
		});
		$(".page-nav input").change(function (e) {
			location.href = "?number=1&size=" + $(this).val() + "${queryParas}";
		});
	});
</script>
