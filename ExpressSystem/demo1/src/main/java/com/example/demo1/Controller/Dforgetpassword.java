package com.example.demo1.Controller;

import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.DeliveryDaoImpl;
import com.example.demo1.User.User;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;


@WebServlet(urlPatterns = "/delivery/forgetpassword")
public class Dforgetpassword extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=utf-8");

        String username = request.getParameter("username");
        UserDao userDao = new DeliveryDaoImpl();
        User user = userDao.getpasswordByusername(username);

        System.out.println("用户信息:" + username);


        params.clear();

        System.out.println("密码查询结束");

        PrintWriter out = response.getWriter();
        if (user == null) {
            // 无查询结果
            out.println("0");
        } else {
            // 返回password
            out.println(user.getPassword());
        }

        out.flush();
        out.close();
    }
}
