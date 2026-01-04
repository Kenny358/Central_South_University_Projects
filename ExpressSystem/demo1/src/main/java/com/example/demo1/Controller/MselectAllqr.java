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
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@WebServlet(urlPatterns = "/manager/selectAllqr")
public class MselectAllqr extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 获取所有信息
        List<JSONObject> res = new ArrayList<>();
        QrDao qrDao = new QrDaoImpl();
        List<Qr> qrs = qrDao.selectAllid();

        System.out.println("查找所有快递信息");
        List<JSONObject> paramsList = new ArrayList<JSONObject>();

        for (int i = 0; i < qrs.size(); i++) {
            JSONObject params1 = new JSONObject();
            params1.put("id", qrs.get(i).getId());
            params1.put("name", qrs.get(i).getName());
            params1.put("tel", qrs.get(i).getTel());
            params1.put("address", qrs.get(i).getAddress());
            params1.put("kinds", qrs.get(i).getKinds());
            params1.put("premission", qrs.get(i).getPermission());
            params1.put("state", qrs.get(i).getState());

            System.out.println(params1);
            paramsList.add(params1);
        }
        System.out.println(paramsList);


        //TODO
        // 构建返回的 JSON 对象
        JSONObject params = new JSONObject();
        params.put("list", paramsList);
        params.put("length", qrs.size());

        // 将结果转换为 JSON 或其他格式（这里演示使用 JSON）
        String jsonResponse = params.toString();

        // 设置响应的内容类型为 JSON
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(jsonResponse);
    }

}
