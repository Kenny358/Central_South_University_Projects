<%--
  Created by IntelliJ IDEA.
  User: Kenny
  Date: 2023/12/10
  Time: 21:01
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8" /><!--设定页面使用的字符集-->
    <meta http-equiv="Content-Language" content="zh-cn" /><!--显示语言的设定-->
    <title>个人简历</title>
    <style>
        #header
        {
            background-color:black;
            color:white;
            text-align:center;
            padding:5px;
        }
        #centerleft
        {
            line-height:30px;
            background-color:#eeeeee;
            height:1100px;
            width:100px;
            float:left;
            padding:5px;
        }
        #mainpart
        {
            float:left;
            padding:10px;
        }
        #footer {
            background-color:black;
            color:white;
            clear:both;
            text-align:center;
            padding:5px;
        }
    </style>
</head>
<!------------------------------------------------------------------>
<body>
<div id="header">
    <h1>个人信息修改页面</h1>
</div>
<!------------------------------------------------------------------>
<div id="centerleft">
    <h3>导航栏</h3>
    <a href="#study" style="text-decoration:none;color:black" >个人信息修改</a>
    <br>

</div>
<!------------------------------------------------------------------>
<div id="mainpart">
    <!--修改界面-->
    <h2>修改账号信息</h2>
    <form method="post" action="http://localhost:8080/demo1_war_exploded/ChangeInfor" enctype="multipart/form-data">
        验证账号：<input type="text" name="id"><br>
        验证密码：<input type="password" name="pwd"><br><br>

        修改密码：<input type="password" name="pwd2"><br>
        修改电话：<input type="text" name="phone"><br>
        修改住址：<input type="text" name="address"><br><br>

        <h3>修改项目经历</h3>
        <table width="400" border="2">
            <tr>
                <th align="center">项目经历</th>
                <th align="center">具体描述</th>
            </tr>
            <tr>
                <th align="center">项目经历1</th>
                <th align="center"><input type="text" name="e1"><br></th>
            </tr>
            <tr>
                <th align="center">项目经历2</th>
                <th align="center"><input type="text" name="e2"><br></th>
            </tr>
            <tr>
                <th align="center">项目经历3</th>
                <th align="center"><input type="text" name="e3"><br></th>
            </tr>
            <tr>
                <th align="center">项目经历4</th>
                <th align="center"><input type="text" name="e4"><br></th>
            </tr>
            <tr>
                <th align="center">项目经历5</th>
                <th align="center"><input type="text" name="e5"><br></th>
            </tr>


        </table>

        头像：
        <input type="text" name="headimgname"><br>
        <input type ="file" name="headimg"><br>


        <input type="submit" value="修改"><input type="reset" value="重新输入">
    </form>



</div>
<!------------------------------------------------------------------>
<div id="footer">
    欢迎关注我的b站：<a href="https://space.bilibili.com/15931069?spm_id_from=333.1007.0.0"/>大魔王Kenny</a>
</div>

</body>
</html>
