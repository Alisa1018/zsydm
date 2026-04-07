<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!doctype html>
<html>
<head>
  <meta charset="UTF-8">
  <title>JSP脚本</title>
</head>
<body>
  <% out.print("Hello，World!"); %>
  <% int i = 4; %>
  <%
    int j = 5;
    out.print(i + j);
  %>
</body>
</html>
