package com.example.demo1.Controller;

import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.ManagerDaoImpl;
import com.example.demo1.User.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;


@WebServlet(urlPatterns = "/manager/login")
public class Mlogin extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 获取请求参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 判断用户密码是否正确
        UserDao userDao = new ManagerDaoImpl();
        User user = userDao.getpasswordByusername(username);

        System.out.println("用户信息:" + username + " " + password);
        params.clear();
        System.out.println("用户密码查找成功");

        // 设置响应的内容类型为纯文本
        //response.setContentType("text/plain");
        PrintWriter out = response.getWriter();

        if (user == null) {
            out.println("0");
        } else if (password.equals(user.getPassword())) {
            out.println("1");
        } else {
            out.println("0");
        }
    }
}
