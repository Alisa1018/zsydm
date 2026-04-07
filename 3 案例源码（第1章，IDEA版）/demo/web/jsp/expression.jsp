<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%!
  int num = 5;
  public int add (int a, int b) {
    return a + b;
  }
%>
<%= num %>
<%= "<br />" %>
<%= add(num, 6) %>