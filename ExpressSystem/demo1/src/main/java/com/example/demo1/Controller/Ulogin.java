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


@WebServlet(urlPatterns = "/user/login")
public class Ulogin extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");

        String username = request.getParameter("username");
        String password = request.getParameter("password");

        UserDao userDao = new UserDaoImpl();
        User user = userDao.getpasswordByusername(username);

        System.out.println("用户信息:" + username + " " + password);
        // 假设params是一个全局变量，这里模拟它的清除动作，以保持与原代码相似
        params.clear();
        System.out.println("用户密码查找成功");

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
