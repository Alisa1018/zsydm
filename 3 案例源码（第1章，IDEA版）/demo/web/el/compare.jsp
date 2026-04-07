<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<% request.setAttribute("motto", "人生的意义，在于追求真、善、美的理想。"); %>
<p>1.${ requestScope.motto }</p>
<p>2.<%= request.getAttribute("motto") %></p>
<p>3.<% out.print(request.getAttribute("motto")); %></p>
<p>4.${ requestScope.username }</p>
<p>5.<%= request.getAttribute("username") %></p>
<p>6.<% out.print(request.getAttribute("username")); %></p>