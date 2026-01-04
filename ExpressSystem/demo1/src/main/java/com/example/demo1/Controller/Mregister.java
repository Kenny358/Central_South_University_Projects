package com.example.demo1.Controller;

import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.ManagerDaoImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet(urlPatterns = "/manager/register")
public class Mregister extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 获取参数值
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 调用 UserDao 进行注册
        UserDao userDao = new ManagerDaoImpl();
        userDao.register(username, password);

        System.out.println("用户信息:" + username + " " + password);

        // 返回成功消息
        String successResponse = "success";


        PrintWriter out = response.getWriter();
        out.println(successResponse);
    }
}
