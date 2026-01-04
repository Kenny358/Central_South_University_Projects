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
import java.util.ArrayList;

@WebServlet(name = "Register",urlPatterns = "/Register")
public class Register extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req,resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置编码方式解决网页乱码问题
        resp.setContentType("text/html;charset=utf-8");
        req.setCharacterEncoding("utf-8");
        resp.setCharacterEncoding("utf-8");

        //获取变量
        String name=req.getParameter("name");
        String pwd=req.getParameter("pwd");
        String pwd2=req.getParameter("pwd2");
        String phone=req.getParameter("phone");
        String address=req.getParameter("address");

        PrintWriter out= resp.getWriter();

        //判断密码是否一致
        if (pwd.equals(pwd2)){
            try {
                Database database=new Database();

                database.insert(name,pwd,phone,address);
                out.println("注册成功！");
                ArrayList<Usedata> usedata=database.getAlluser();
//                out.println("总表里面共有："+usedata.size());
//                for (Usedata each:usedata){
//                    out.println(each.getUid()+"-"+each.getName()+"-"+each.getPassword()+"-"+each.getPhone()+"-"+each.getAddress());
//                }
                out.println("您的id与信息请查收~");
                int i=0;
                for (Usedata each:usedata){
                    i++;
                    if (i ==usedata.size()){
                        out.println(each.getUid()+"-"+each.getName()+"-"+each.getPassword()+"-"+each.getPhone()+"-"+each.getAddress());
                    }
                }

                out.println("请返回登录界面"+"<a href=\"http://localhost:8080/demo1_war_exploded/\">返回登录</a>");

            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                out.println("注册失败");

            } catch (SQLException e) {
                e.printStackTrace();
                out.println("注册失败");
            }
        }
        else {
            out.println("两次输入的密码不一致，请返回重新注册"+"<a href=\"http://localhost:8080/demo1_war_exploded/Register.jsp\">返回注册</a>");
        }

    }
}
