<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!doctype html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
  <title>图书捐赠</title>
</head>
<body>
  <form action="/demo/books/donate" method="post">
    <label>图书名称：<input type="text" name="book_name"></label>
    <label>捐赠数量：<input type="number" name="number" value="1"></label>
    <button type="submit">确认捐赠</button>
  </form>
  <p style="color: red;">${requestScope.mess}</p>
  <hr>
  <p>已收捐赠图书列表：</p>
  <c:forEach items="${applicationScope.books}" var="book" varStatus="status">
    <p>${status.count}.《${book.key}》，数量：${book.value} </p>
  </c:forEach>
</body>
</html>
