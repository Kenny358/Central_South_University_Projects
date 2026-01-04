package com.example.demo1.Controller;

import com.alibaba.fastjson.JSONObject;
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

@WebServlet(urlPatterns = "/manager/getqrinfor")
public class Mgetqrinfor extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 获取参数值
        int id = Integer.parseInt(request.getParameter("id"));

        // 获取对应id的信息
        QrDao qrDao = new QrDaoImpl();
        Qr qr = qrDao.getqrinforByid(id);

        System.out.println("查找所有快递信息");

        //todo
        // 构建返回的 JSON 对象
        JSONObject params = new JSONObject();

        if (qr == null) {
            System.out.println("无此信息");
            params.put("result", "0");
        } else {
            params.put("id", qr.getId());
            params.put("name", qr.getName());
            params.put("tel", qr.getTel());
            params.put("address", qr.getAddress());
            params.put("kinds", qr.getKinds());
            params.put("permission", qr.getPermission());
            params.put("state", qr.getState());
            System.out.println(params);
        }

        // 将结果转换为 JSON 或其他格式（这里演示使用 JSON）
        String jsonResponse = params.toString();

        // 设置响应的内容类型为 JSON
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(jsonResponse);
    }
}
