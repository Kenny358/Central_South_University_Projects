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

@WebServlet(urlPatterns = "/manager/selectall")
public class Mselectall extends HttpServlet {

    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 查找用户
        UserDao userDao = new ManagerDaoImpl();
        User user = userDao.selectAll();

        // 假设params是一个全局变量，这里模拟它的清除动作，以保持与原代码相似
        params.clear();
        params.put("id", user.getId());
        params.put("username", user.getUsername());
        params.put("password", user.getPassword());
        System.out.println("管理员查找成功");

        //TODO
        // 将params以JSON格式返回给客户端
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println("{\"id\":\"" + user.getId() + "\",\"username\":\"" + user.getUsername() + "\",\"password\":\"" + user.getPassword() + "\"}");
    }
}
