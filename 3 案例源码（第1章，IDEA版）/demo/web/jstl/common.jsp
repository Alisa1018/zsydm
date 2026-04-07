<%@ page contentType="text/html;charset=UTF-8" language="java" import="java.util.HashMap" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<c:set var="motto_01" value="绳锯木断" scope="session" />
<c:set var="motto_02">水滴石穿</c:set>
<c:set var="motto_03" value="锲而舍之，朽木不折 —— <荀子·劝学>" />
<% pageContext.setAttribute("poem", new HashMap<>()); %>
<c:set target="${poem}" property="yan" value="黑发不知勤学早，白首方悔读书迟" />
<c:set target="${poem}" property="lu">纸上得来终觉浅，绝知此事要躬行</c:set>
<p>1.${motto_01}，${motto_02}</p>
<p>2.${poem}</p>
<p>3.<c:out value="${motto_03}" default="荀子·劝学"/></p>
<p>4.<c:out value="${epigram}">锲而不舍，金石可镂</c:out></p>
<c:remove var="motto_03" />
<p>5.${motto_03}</p>