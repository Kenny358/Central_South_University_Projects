package servlet;

import util.userlogin;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;


@WebServlet(name = "androidlogin",urlPatterns = "/AndroidLogin")
public class AndroidLogin extends HttpServlet {
    private static final long serialVersionUID=1L;

    public AndroidLogin(){
        super();
    }

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        //todo:
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        doGet(req,resp);

        //设置客户端解码格式
        resp.setContentType("text/html;charset=utf-8");
        resp.setCharacterEncoding("UTF-8");

        boolean b=false;
        userlogin MyPOJO=new userlogin();

        //根据标识名获取JSP文件中表单所包含的参数
        String id=req.getParameter("id");
        String password=req.getParameter("password");
        String result="";

        b=MyPOJO.isuserlogin(id,password);//使用模型对账号和密码进行验证，返回一个布尔对象
        PrintWriter out= resp.getWriter();//回应请求
        if (b){
            //若验证结果为真，则跳转到登录成功页面
            result="success";
        }else {
            //若验证结果为假，跳转到登录失败页面
            result="fail";
        }
        out.write(result);
        out.flush();
        out.close();
        System.out.println(result);

    }
}
