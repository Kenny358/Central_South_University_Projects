package com.example.demo1.Controller;


import com.example.demo1.Dao.QrDao;
import com.example.demo1.DaoImpl.QrDaoImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(urlPatterns = "/delivery/updatestate")
public class Dupdatestate extends HttpServlet {
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");

        int id = Integer.parseInt(request.getParameter("id"));
        String state = request.getParameter("state");

        QrDao qrDao = new QrDaoImpl();
        qrDao.updateQrstate(id, state);

        System.out.println("状态信息:" + id + " " + state);
        System.out.println("状态修改结束");

        PrintWriter out = response.getWriter();
        out.println("success");
        out.flush();
        out.close();
    }
}
