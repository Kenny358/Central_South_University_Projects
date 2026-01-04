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


@WebServlet(urlPatterns = "/user/selectall")
public class Uselectall extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 查找用户
        UserDao userDao = new UserDaoImpl();
        User user = userDao.selectAll();

        params.clear();
        params.put("id",user.getId());
        params.put("username",user.getUsername());
        params.put("password",user.getPassword());
        System.out.println("用户查找成功");

        // 将参数写回响应
        PrintWriter out = response.getWriter();
        out.println(params);
    }

}
