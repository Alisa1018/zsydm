<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%!
  int num = 5;
  public int add (int a, int b) {
    return a + b;
  }
%>
<%
  out.print(num);
  out.print("<br />");
  out.print(add(num , 6));
%>
