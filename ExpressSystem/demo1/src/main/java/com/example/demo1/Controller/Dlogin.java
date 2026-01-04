package com.example.demo1.Controller;


import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.DeliveryDaoImpl;
import com.example.demo1.User.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;


@WebServlet(urlPatterns = "/delivery/login")
public class Dlogin extends HttpServlet {

    private Map<String,Object> params = new HashMap<>();
    private static final long serialVersionUID = 1L;



    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 判断用户密码是否正确
        UserDao userDao = new DeliveryDaoImpl();
        User user = userDao.getpasswordByusername(username);

        System.out.println("用户信息:" + username + " " + password);
        System.out.println("用户密码查找成功");

        // 设置响应内容类型
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");

        // 将认证结果以字符串形式发送回客户端
        PrintWriter out = response.getWriter();
        if (user == null) {
            out.print("0");
        } else if (password.equals(user.getPassword())) {
            out.print("1");
        } else {
            out.print("0");
        }
        out.flush();
        out.close();

    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);
    }
}
