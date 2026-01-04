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


@WebServlet(urlPatterns = "/user/getqrinfor")
public class Ugetqrinfor extends HttpServlet {

    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=utf-8");
        response.setCharacterEncoding("UTF-8");
        // 获取请求参数
        int id = Integer.parseInt(request.getParameter("id"));

        // 查询快递信息
        QrDao qrDao = new QrDaoImpl();
        Qr qr = qrDao.getQrinfor(id);

        System.out.println("查询信息:" + id);

        params.clear();

        // 构建参数

        System.out.println("用户查询快递信息");

        if (qr == null) {
            System.out.println("无此快递");
            PrintWriter out = response.getWriter();
            out.println("0");
        } else {
            System.out.println("查找成功");
            System.out.println("查找成功");
            params.put("name",qr.getName());
            params.put("tel",qr.getTel());
            params.put("address",qr.getAddress());
            params.put("kinds",qr.getKinds());
            params.put("state",qr.getState());
            System.out.println(params);
            // 将参数写回响应
            PrintWriter out = response.getWriter();
            //out.println(params);
            out.print("姓名为：" + qr.getName() + ",电话为：" + qr.getTel() + ",派送地址为：" + qr.getAddress()
                    + ",快递种类为：" + qr.getKinds() + ",快递状态为：" + qr.getState());

        }
    }

}
