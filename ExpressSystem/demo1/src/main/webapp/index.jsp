<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>登录页面</title>
</head>
<style type="text/css">
    .blank{
        height: 100px;
        width: auto;
    }

    .login-card {
        width: 300px;
        margin: 0 auto;
        padding: 20px;
        border: 1px solid #ccc;
        border-radius: 10px;
        background-color: #e8e8e8;
        box-shadow: 2px 2px 10px #ccc;
    }

    .card-header {
        text-align: center;
        margin-bottom: 20px
    }

    .card-header .log {
        margin: 0;
        font-size: 24px;
        color: black;
    }

    .form-group {
        margin-bottom: 15px;
    }

    label {
        font-size: 18px;
        margin-bottom: 5px;
    }

    input[type="text"], input[type="password"] {
        width: 100%;
        padding: 12px 20px;
        font-size: 16px;
        border: 1px solid #ccc;
        border-radius: 4px;
        box-sizing: border-box;
        transition: 0.5s;
    }

    input[type="submit"] {
        width: 100%;
        background-color: #333;
        color: white;
        padding: 14px 20px;
        margin: 8px 0;
        border: none;
        border-radius: 4px;
        cursor: pointer;
    }

    input[type="submit"]:hover {
        background-color: #ccc;
        color: black;
    }

</style>

<body>
<div class="blank">

</div>

<div class="login-card">
<div class="card-header">
    <div class="log">管理员登录</div>
</div>

<form method="post" action="http://localhost:8080/demo1_war_exploded/Login">
    <div class="form-group">
        <label>账号：</label>
        <input type="text" name="id">
    </div>

    <div class="form-group">
        <label>密码：</label>
        <input type="password" name="pwd">
    </div>

    <div class="form-group">
        <input type="submit" value="登录"><input type="reset" value="重新输入"><br>
        <a href="http://localhost:8080/demo1_war_exploded/Register.jsp">点我注册</a>
    </div>

</form>


</div>
</body>
</html>