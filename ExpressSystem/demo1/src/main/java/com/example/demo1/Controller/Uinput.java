package com.example.demo1.Controller;

import com.example.demo1.Dao.QrDao;
import com.example.demo1.DaoImpl.QrDaoImpl;
import com.example.demo1.User.Qr;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet(urlPatterns = "/user/input")
public class Uinput extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");

        String name = request.getParameter("name");
        String tel = request.getParameter("tel");
        String address = request.getParameter("address");
        String kinds = request.getParameter("kinds");

        QrDao qrDao = new QrDaoImpl();
        Qr qr = qrDao.createQR(name, tel, address, kinds);

        System.out.println("二维码信息:" + name + " " + tel + " " + address + " " + kinds);

        params.clear();

        System.out.println("二维码创建成功");
        if (qr == null) {
            PrintWriter out = response.getWriter();
            out.println("0");
        } else {
            PrintWriter out = response.getWriter();
            out.println(qr.getId());
        }
    }


}
