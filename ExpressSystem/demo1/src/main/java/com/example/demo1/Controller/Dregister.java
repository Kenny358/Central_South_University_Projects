package com.example.demo1.Controller;


import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.DeliveryDaoImpl;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/delivery/register")
public class Dregister extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        //todo
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username").trim();
        String password = request.getParameter("password").trim();

        // 注册用户
        UserDao userDao = new DeliveryDaoImpl();
        userDao.register(username, password);

        System.out.println("用户信息:" + username + " " + password);



//        // 返回注册成功的消息
//        response.getWriter().write("success");
        // 返回成功消息
        PrintWriter out = response.getWriter();
        out.println("success");
    }
}
