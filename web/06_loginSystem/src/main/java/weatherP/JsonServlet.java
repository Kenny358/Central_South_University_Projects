package weatherP;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

@WebServlet("/JsonServlet")
public class JsonServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        //设置编码方式解决网页乱码问题
        response.setContentType("text/html;charset=utf-8");
        request.setCharacterEncoding("utf-8");
        response.setCharacterEncoding("utf-8");
        // 替换成你实际的API地址
        String apiUrl = "https://devapi.heweather.net/v7/weather/now?location=xxx&key=xxx";

        // 获取JSON数据
        String jsonData = JsonFetcher.fetchJson(apiUrl);

        // 将JSON数据存储在请求属性中
        request.setAttribute("jsonData", jsonData);

        // 转发到JSP页面
        RequestDispatcher dispatcher = request.getRequestDispatcher("/displayJson.jsp");
        dispatcher.forward(request, response);
    }
}
