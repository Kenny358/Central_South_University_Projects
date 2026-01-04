package com.example.demo1.Controller;

import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.UserDaoImpl;
import com.example.demo1.User.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;


@WebServlet(urlPatterns = "/user/forgetpassword")
public class Uforgetpassword extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");

        // 获取请求参数
        String username = request.getParameter("username");

        // 查询用户密码
        UserDao userDao = new UserDaoImpl();
        User user = userDao.getpasswordByusername(username);

        System.out.println("用户信息:" + username);

        // 构建参数

        System.out.println("密码查询结束");

        if (user == null) { // 无查询结果
            PrintWriter out = response.getWriter();
            out.println("0");
        } else { // 返回password
            PrintWriter out = response.getWriter();
            out.println(user.getPassword());
        }

        // 将参数写回响应
        PrintWriter out = response.getWriter();
        out.println(params.toString());
    }




}
