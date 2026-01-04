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


@WebServlet(urlPatterns = "/delivery/selectall")
public class Dselectall extends HttpServlet {
    private Map<String, Object> params=new HashMap<>();

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 查找用户
        UserDao userDao = new DeliveryDaoImpl();
        User user = userDao.selectAll();

        params.put("id", user.getId());
        params.put("username", user.getUsername());
        params.put("password", user.getPassword());
        System.out.println("快递员查找成功");

        // 设置响应内容类型
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        // 将用户信息以JSON格式发送回客户端
        PrintWriter out = response.getWriter();
        out.print(params);
        out.flush();
    }
}
