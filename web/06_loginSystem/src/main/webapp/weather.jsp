<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Weather Information</title>
</head>
<body>
<h1>Weather Information</h1>
<c:if test="${not empty weatherInfo}">
    <p>Code: ${weatherInfo.code}</p>
    <p>Update Time: ${weatherInfo.updateTime}</p>
    <!-- 添加其他属性... -->
</c:if>
</body>
</html>
