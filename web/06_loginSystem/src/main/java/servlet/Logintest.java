package servlet;

import db.Database;
import model.Usedata;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet(name = "Logintest111",urlPatterns = "/Login111")
public class Logintest extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置编码方式解决网页乱码问题
        resp.setContentType("text/html;charset=utf-8");
        req.setCharacterEncoding("utf-8");
        resp.setCharacterEncoding("utf-8");

        //获取变量
        //int id=Integer.parseInt(req.getParameter("id"));
        String pwd=req.getParameter("pwd");

        int id=Integer.parseInt(req.getParameter("id"));

        PrintWriter out= resp.getWriter();
        //out.println("输入的id为："+id+"输入的密码："+pwd);


        try {
            Database database=new Database();

            //判断用户输入
            Usedata usedata=database.login(id,pwd);
            if (usedata==null){
                out.println("该用户不存在或者密码错误"+"<a href=\"http://localhost:8080/demo1_war_exploded/\">返回登录</a>");
            }
            else {
                out.println("欢迎登录"+usedata.getName());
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
