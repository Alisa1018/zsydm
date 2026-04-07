<%@ page pageEncoding="UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!doctype html>
<html>
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, user-scalable=no, initial-scale=1.0, maximum-scale=1.0, minimum-scale=1.0">
  <meta http-equiv="X-UA-Compatible" content="ie=edge">
  <link rel="stylesheet" href="${root}/assets/css/app.css">
  <script type="text/javascript" src="${root}/assets/js/jquery-3.6.0.min.js"></script>
  <script type="text/javascript" src="${root}/assets/js/app.js"></script>
  <title>报名系统</title>
</head>
<body>
<section id="header">
  <span>${applicationScope.site.site_school}</span>
  <span>${applicationScope.site.site_name}</span>
</section>