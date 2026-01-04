package profile;


import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/homepage")
public class HomePageServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 在这里获取个人主页信息，如个人资料和项目经历等，并将它们设置为请求属性，传递给 JSP 页面

        Person person = new Person();
        person.setName("John Doe");
        person.setPhone("123456789");
        person.setBio("Hello, I'm John Doe!");

        List<Project> projects = new ArrayList<>();
        projects.add(new Project("Project 1", "Description 1"));
        projects.add(new Project("Project 2", "Description 2"));

        request.setAttribute("person", person);
        request.setAttribute("projects", projects);

        // 转发到 JSP 页面进行渲染
        RequestDispatcher dispatcher = request.getRequestDispatcher("homepage.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 处理表单提交操作并更新数据到数据库或文件系统
        // 根据表单中提交的数据，更新个人主页信息

        String name = request.getParameter("name");
        String phone = request.getParameter("phone");
        String bio = request.getParameter("bio");

        // 更新数据库或文件系统中的数据


        // 重定向到个人主页
        response.sendRedirect(request.getContextPath() + "/homepage");
    }

}
