package com.example.demo1.Controller;


import java.io.*;
import java.util.HashMap;
import java.util.Map;
import javax.servlet.http.*;
import javax.servlet.annotation.*;
import com.example.demo1.Dao.QrDao;
import com.example.demo1.Dao.UserDao;
import com.example.demo1.DaoImpl.QrDaoImpl;
import com.example.demo1.DaoImpl.UserDaoImpl;
import com.example.demo1.User.Qr;
import com.example.demo1.User.User;

@WebServlet("/delivery/getqrinfor")
public class Dgetqrinfor extends HttpServlet {
    private Map<String,Object> params = new HashMap<>();
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=utf-8");

        PrintWriter out = response.getWriter();

        String username = request.getParameter("username").trim();
        String id = request.getParameter("id").trim();

        QrDao qrDao = new QrDaoImpl();
        Qr qr = qrDao.getQrinforpermission(Integer.parseInt(id) , username);

        System.out.println("查询信息:" + id + " " + username);
        params.clear();
        System.out.println("快递员权限查询");
        if(qr == null){
            System.out.println("无权限查看");
            out.print("0");
        }
        if(username.equals(qr.getPermission())){
            qr = qrDao.getQrinfor(Integer.parseInt(id));
            params.put("name",qr.getName());
            params.put("tel",qr.getTel());
            params.put("address",qr.getAddress());
            params.put("kinds",qr.getKinds());
            params.put("state",qr.getState());
            System.out.println("姓名为：" + qr.getName() + ",电话为：" + qr.getTel() + ",派送地址为：" + qr.getAddress()
                    + ",快递种类为：" + qr.getKinds() + ",快递状态为：" + qr.getState());
            out.print("姓名为：" + qr.getName() + ",电话为：" + qr.getTel() + ",派送地址为：" + qr.getAddress()
                    + ",快递种类为：" + qr.getKinds() + ",快递状态为：" + qr.getState());
            //out.println("params");

        }
        else{
            System.out.println("无权限查看");
            out.print("0");
        }

        out.flush();
        out.close();
    }

    public void destroy() {
    }
}

