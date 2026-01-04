package servlet;

import db.Database;
import model.Usedata;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet(name = "LoginServlet",urlPatterns = "/Login")
public class LoginServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置编码方式解决网页乱码问题
        resp.setContentType("text/html;charset=utf-8");
        req.setCharacterEncoding("utf-8");
        resp.setCharacterEncoding("utf-8");

        //获取变量
        int id=Integer.parseInt(req.getParameter("id"));
        String pwd=req.getParameter("pwd");

        PrintWriter out= resp.getWriter();
        //out.println("输入的id为："+id+"输入的密码："+pwd+"<br>");

        try {
            Database database=new Database();

            //判断用户输入
            Usedata usedata=database.login(id,pwd);
            if (usedata==null){
                out.println("该用户不存在或者密码错误"+"<a href=\"http://localhost:8080/demo1_war_exploded/\">返回登录</a>");
            }
            else {
//                out.println("<h2>欢迎登录"+usedata.getName()+"</h2>"+"<br><br>");
//
//                out.println("<br>"+usedata.getPhone()+"<br>"+usedata.getE1());
//                out.println("<br><br>点击进入个人首页"+"<a href=\"http://localhost:8080/demo1_war_exploded/person.jsp\">个人首页</a>");
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head>");
                out.println("<meta http-equiv=\"Content-Type\" content=\"text/html; charset=UTF-8\"/>");
                out.println("<meta http-equiv=\"Content-Language\" content=\"zh-cn\"/>");
                out.println("<title>个人简历</title>");
                out.println("<style>");
                out.println("#header {");
                out.println("    background-color:black;");
                out.println("    color:white;");
                out.println("    text-align:center;");
                out.println("    padding:5px;");
                out.println("}");
                out.println("#centerleft {");
                out.println("    line-height:30px;");
                out.println("    background-color:#eeeeee;");
                out.println("    height:1100px;");
                out.println("    width:100px;");
                out.println("    float:left;");
                out.println("    padding:5px;");
                out.println("}");
                out.println("#mainpart {");
                out.println("    float:left;");
                out.println("    padding:10px;");
                out.println("}");
                out.println("#footer {");
                out.println("    background-color:black;");
                out.println("    color:white;");
                out.println("    clear:both;");
                out.println("    text-align:center;");
                out.println("    padding:5px;");
                out.println("}");
                out.println("</style>");
                out.println("</head>");
                out.println("<body>");

                out.println("<div id=\"header\">");
                out.println("<h1>个人信息</h1>");
                out.println("</div>");

                out.println("<div id=\"centerleft\">");
                out.println("<h3>导航栏</h3>");
                out.println("<a href=\"#study\" style=\"text-decoration:none;color:black\" >个人信息</a><br>");

                out.println("</div>");

                out.println("<div id=\"mainpart\">");
                out.println("<h2>欢迎登录"+usedata.getName()+"</h2>"+"<br>");//用户名
                out.println("<h2 id=\"study\">个人信息");
//                out.println("<img src=\"img/\" alt=\"\" title=\"猫猫\" align=\"right\" width=\"540px\" height=\"315px\" ");
//                out.println("style=\"border-width: 8px;border-style: solid;border-color: brown;\"/>");
                out.println("</h2>");
                out.println("<p>");


                out.println("<br>电话： "+usedata.getPhone()+"<br>");
                out.println("<br>地址： "+usedata.getAddress()+"<br>");


                out.println("<table width=\"400\" border=\"2\">");
                out.println("    <tr>");
                out.println("        <th align=\"center\">项目经历</th>");
                out.println("        <th align=\"center\">具体描述</th>");
                out.println("    </tr>");
                out.println("    <tr>");
                out.println("        <th align=\"center\">项目经历1</th>");
                out.println("        <th align=\"center\">"+usedata.getE1()+"</th>");
                out.println("    </tr>");
                out.println("    <tr>");
                out.println("        <th align=\"center\">项目经历2</th>");
                out.println("        <th align=\"center\">"+usedata.getE2()+"</th>");
                out.println("    </tr>");
                out.println("    <tr>");
                out.println("        <th align=\"center\">项目经历3</th>");
                out.println("        <th align=\"center\">"+usedata.getE3()+"</th>");
                out.println("    </tr>");
                out.println("    <tr>");
                out.println("        <th align=\"center\">项目经历4</th>");
                out.println("        <th align=\"center\">"+usedata.getE4()+"</th>");
                out.println("    </tr>");
                out.println("    <tr>");
                out.println("        <th align=\"center\">项目经历5</th>");
                out.println("        <th align=\"center\">"+usedata.getE5()+"</th>");
                out.println("    </tr>");
                out.println("</table>");


                out.println("<br><br>图片： "+usedata.getHeadimg()+"<br>");
                //out.println("<img src=\"img/\""+"\""+usedata.getHeadimg()+"\""+" alt=\"\"><br>");
//                out.println("<img style=\"width: 300px;height: 200px\" src=\"img/车轨.jpg\" alt=\"\"><br>");
                out.println("<img style=\"width: 300px;height: 200px\" src=\"img/"+usedata.getHeadimg()+"\" alt=\"\"><br>");
                //<img src="/img/"+usedata.getHeadimg() alt=""><br>

                out.println("<br><br>点击这里修改个人信息： "+"<a href=\"http://localhost:8080/demo1_war_exploded/person.jsp\">修改个人信息页面</a>");


                out.println("</p>");

                //图片,路径:D:\Servlet\java\demo1\src\main\webapp\img
//                Part part=req.getPart("headimg");
//                String filename=part.getSubmittedFileName();
//                String path="D:\\Servlet\\java\\demo1\\src\\main\\webapp\\img";
//                path+=filename;
//                part.write(path);
//                //封装
//                usedata.setHeadimg(filename);

//                out.println("<br><h2 id=\"Myimg\">个人图片");
//                out.println("</h2>");
//                out.println("<input type = \"file\" name=\"headimg\"><br>");//上传图片




                out.println("</div>");

                out.println("<div id=\"footer\">");
                out.println("欢迎关注我的b站：大魔王Kenny");
                out.println("</div>");

                out.println("</body>");
                out.println("</html>");


                //out.println("ok");
            }

        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req,resp);
    }
}
