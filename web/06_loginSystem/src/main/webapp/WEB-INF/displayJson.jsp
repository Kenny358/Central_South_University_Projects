<%--
  Created by IntelliJ IDEA.
  User: Kenny
  Date: 2023/12/11
  Time: 15:23
  To change this template use File | Settings | File Templates.
--%>
<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>JSON Display</title>
</head>
<body>

<h2>JSON Data</h2>

<%-- 获取JSON数据并显示 --%>
<pre><%= request.getAttribute("jsonData") %></pre>

</body>
</html>

