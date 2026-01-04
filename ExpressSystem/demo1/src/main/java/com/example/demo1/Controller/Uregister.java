package com.example.demo1.Controller;

import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.UserDaoImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;


@WebServlet(urlPatterns = "/user/register")
public class Uregister extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 获取请求参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 调用UserDao注册用户
        UserDao userDao = new UserDaoImpl();
        userDao.register(username, password);

        System.out.println("用户信息:" + username + " " + password);

        // 返回成功消息
        PrintWriter out = response.getWriter();
        out.println("success");
    }

}
