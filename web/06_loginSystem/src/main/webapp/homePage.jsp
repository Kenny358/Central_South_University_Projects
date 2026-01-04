<%--
  Created by IntelliJ IDEA.
  User: Kenny
  Date: 2023/12/10
  Time: 20:36
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>My Homepage</title>
    <!-- 可以添加样式表链接和其他必要的脚本 -->
</head>
<body>
<h1>My Homepage</h1>

<h2>Personal Information</h2>
<form action="${pageContext.request.contextPath}/homepage" method="POST">
    <label for="name">Name:</label>
    <input type="text" id="name" name="name" value="${person.name}">
    <br>
    <label for="phone">Phone:</label>
    <input type="text" id="phone" name="phone" value="${person.phone}">
    <br>
    <label for="bio">Bio:</label>
    <textarea id="bio" name="bio">${person.bio}</textarea>
    <br>
    <input type="submit" value="Save">
</form>

<h2>Project Experience</h2>
<table>
    <thead>
    <tr>
        <th>Name</th>
        <th>Description</th>
        <th></th>
    </tr>
    </thead>
    <tbody>
    <c:forEach var="project" items="${projects}">
        <tr>
            <td>${project.name}</td>
            <td>${project.description}</td>
            <td>
                <a href="${pageContext.request.contextPath}/edit?projectId=${project.id}">Edit</a>
                <a href="${pageContext.request.contextPath}/delete?projectId=${project.id}">Delete</a>
            </td>
        </tr>
    </c:forEach>
    </tbody>
</table>

<h2>Change Photo</h2>
<form action="${pageContext.request.contextPath}/upload" method="POST" enctype="multipart/form-data">
    <input type="file" name="photo">
    <input type="submit" value="Upload">
</form>
</body>
</html>
