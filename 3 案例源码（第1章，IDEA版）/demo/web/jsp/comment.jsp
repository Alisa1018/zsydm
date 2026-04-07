<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!-- 此处为HTML注释，在前端HTML源代码可以看到 -->
<!-- HTML注释中嵌入了JSP脚本，<% String a = "富强"; %> -->
<!-- HTML注释中嵌入了JSP声明，<%! String b = "民主"; %> -->
<!-- HTML注释中嵌入了JSP表达式，<%= a %> -->
<%-- JSP注释中嵌入了JSP脚本，<% String c = "文明"; %> --%>
<%-- JSP注释中嵌入了JSP声明，<%! String d = "和谐"; %> --%>
<%-- JSP注释中嵌入了JSP表达式，<%= c %> --%>
<%
  // 单行注释
  String e = "创新";
  /* 多行
  注释
   */
  out.print(e);
%>
<%= a %> <%= b %> <%= e %>