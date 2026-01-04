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

@WebServlet(urlPatterns = "/manager/forgetpassword")
public class Mforgetpassword extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 获取参数值
        String username = request.getParameter("username");

        // 调用 UserDao 进行密码查询
        UserDao userDao = new ManagerDaoImpl();
        User user = userDao.getpasswordByusername(username);

        System.out.println("用户信息:" + username);

        // 清空params变量（不清楚params的定义，假设是全局变量）
        params.clear();

        System.out.println("密码查询结束");

        // 根据查询结果返回相应的内容
        if (user == null) { // 无查询结果
            // 返回 "0" 表示无查询结果
            sendResponse(response, "0");
        } else {
            // 返回用户密码
            sendResponse(response, user.getPassword());
        }
    }

    // 辅助方法，发送响应
    private void sendResponse(HttpServletResponse response, String content) throws IOException {
        // 设置响应的内容类型为文本
        response.setContentType("text/html;charset=utf-8");
        PrintWriter out = response.getWriter();
        out.println(content);
    }
}
