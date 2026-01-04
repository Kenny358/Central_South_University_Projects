package profile;

import db.Database;
import db.managerdb;
import model.Usedata;

import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.Part;
import java.io.IOException;
import java.io.PrintWriter;
import java.sql.SQLException;

@WebServlet("/ChangeInfor")
@MultipartConfig
public class ChangeInfor extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //设置编码方式解决网页乱码问题
        resp.setContentType("text/html;charset=utf-8");
        req.setCharacterEncoding("utf-8");
        resp.setCharacterEncoding("utf-8");

        //获取变量
        int id=Integer.parseInt(req.getParameter("id"));
        String pwd=req.getParameter("pwd");

        int idqr=Integer.parseInt(req.getParameter("idqr"));
        String name=req.getParameter("name");
        String phone=req.getParameter("phone");
        String address=req.getParameter("address");
        String kinds=req.getParameter("kinds");
        String state=req.getParameter("state");
        String permission=req.getParameter("permission");
//        String e1=req.getParameter("e1");
//        String e2=req.getParameter("e2");
//        String e3=req.getParameter("e3");
//        String e4=req.getParameter("e4");
//        String e5=req.getParameter("e5");
//        String headimg=req.getParameter("headimgname");

        //图片,路径:D:\Servlet\java\demo1\src\main\webapp\img
//        Part part=req.getPart("headimg");
//        String filename=part.getSubmittedFileName();
//        String path="D:\\Servlet\\java\\demo1\\src\\main\\webapp\\img\\";
//        path+=filename;
//        part.write(path);


        PrintWriter out= resp.getWriter();

        try {
            Database database=new Database();

            //判断用户输入
            managerdb usedata=database.login(id,pwd);
            if (usedata==null){
                out.println("该用户不存在或者密码错误"+"<a href=\"http://localhost:8080/demo1_war_exploded/person.jsp\">返回快递修改页面</a>");
            }
            else {
                /////////////////////////
                //封装
                //usedata.setHeadimg(filename);

                database.update(idqr,name,phone,address,kinds,state,permission);
                out.println("更改成功！"+"<a href=\"http://localhost:8080/demo1_war_exploded/person.jsp\">返回快递修改页面</a>");
            }

        }catch (ClassNotFoundException e) {
            e.printStackTrace();
            out.println("修改失败");

        } catch (SQLException e) {
            e.printStackTrace();
            out.println("修改失败");
        }

    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doPost(req,resp);
    }
}
