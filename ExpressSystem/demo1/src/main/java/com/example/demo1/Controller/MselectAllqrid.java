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
import java.util.List;
import java.util.Map;

@WebServlet(urlPatterns = "/manager/selectAllqrid")
public class MselectAllqrid extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        // 获取所有id
        QrDao qrDao = new QrDaoImpl();
        List<Qr> qrs = qrDao.selectAllid();

        System.out.println("查找所有快递信息");
        Map<String, Object> params = new HashMap<>();

        for (int i = 0; i < qrs.size(); i++) {
            params.put("id" + i, qrs.get(i).getId());
        }
        params.put("length", qrs.size());

        // 将结果转换为 JSON 或其他格式（这里演示使用 JSON）
        String jsonResponse = convertMapToJson(params);

        // 设置响应的内容类型为 JSON
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.println(jsonResponse);
    }

    // 示例：将 Map 转换为 JSON 格式的字符串（实际项目中请使用相关 JSON 库）
    private String convertMapToJson(Map<String, Object> map) {
        StringBuilder json = new StringBuilder();
        json.append("{");
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            json.append("\"").append(entry.getKey()).append("\":");
            if (entry.getValue() instanceof String) {
                json.append("\"").append(entry.getValue()).append("\",");
            } else {
                json.append(entry.getValue()).append(",");
            }
        }
        if (!map.isEmpty()) {
            json.deleteCharAt(json.length() - 1);
        }
        json.append("}");
        return json.toString();
    }
}
