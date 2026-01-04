<%--
  Created by IntelliJ IDEA.
  User: Kenny
  Date: 2023/12/4
  Time: 16:26
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>注册页面</title>
</head>
<style type="text/css">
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
<div class="login-card">
    <div class="card-header">
        <div class="log">注册</div>
    </div>


<form method="post" action="http://localhost:8080/demo1_war_exploded/Register">

    <div class="form-group">
        <label>用户名：</label>
        <input type="text" name="name"><br>
    </div>
    <div class="form-group">
        <label>密码：</label>
        <input type="password" name="pwd"><br>
    </div>

    <div class="form-group">
        <label>确认密码：</label>
        <input type="password" name="pwd2"><br>
    </div>
    <div class="form-group">
        <label>电话：</label>
        <input type="text" name="phone"><br>
    </div>
    <div class="form-group">
        <label>住址：</label>
        <input type="text" name="address"><br>
    </div>

    <div class="form-group">
    <input type="submit" value="注册"><input type="reset" value="重新输入">
    </div>

</form>



</div>
</body>
</html>
