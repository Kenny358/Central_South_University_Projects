package com.example.demo1.Controller;

import com.example.demo1.Dao.QrDao;
import com.example.demo1.DaoImpl.QrDaoImpl;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet(urlPatterns = "/manager/updatepermission")
public class Mupdatepermission extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 获取参数值
        int id = Integer.parseInt(request.getParameter("id"));
        String permission = request.getParameter("permission");

        // 调用 QrDao 进行权限更新
        QrDao qrDao = new QrDaoImpl();
        qrDao.updateQrpermission(id, permission);

        System.out.println("权限信息:" + id + " " + permission);
        System.out.println("权限修改结束");

        // 返回 "success" 表示成功
        sendResponse(response, "success");
    }

    // 辅助方法，发送响应
    private void sendResponse(HttpServletResponse response, String content) throws IOException {
        // 设置响应的内容类型为文本
        response.setContentType("text/html;charset=utf-8");
        PrintWriter out = response.getWriter();
        out.println(content);
    }
}
