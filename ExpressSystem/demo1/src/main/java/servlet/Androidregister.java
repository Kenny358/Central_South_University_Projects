package servlet;

import util.register;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet(name = "androidregister",urlPatterns = "/Androidregister")
public class Androidregister extends HttpServlet {
    private static final long serialVersionUID=1L;

    public Androidregister(){
        super();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //todo:
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);

        resp.setContentType("text/html;charset=utf-8");
        resp.setCharacterEncoding("UTF-8");

        boolean b=false;
        register myPOJO=new register();

        String id=req.getParameter("id");
        String password=req.getParameter("password");
        String email=req.getParameter("email");

        String result="";

        b=myPOJO.userregister(id,password,email);//连接数据库，输入用户信息

        PrintWriter out=resp.getWriter();//回应请求
        if (b){
            result="success";
        }else {
            result="fail";
        }
        out.write(result);
        out.flush();
        out.close();
        System.out.println("register:"+result);



    }
}
