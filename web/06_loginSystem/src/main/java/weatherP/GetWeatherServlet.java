package weatherP;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClientBuilder;
import org.apache.http.util.EntityUtils;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.text.ParseException;

/**
 * 获取天气信息的Servlet
 */
@WebServlet(name = "GetWeatherServlet", urlPatterns = "/GetWeatherServlet")
public class GetWeatherServlet extends HttpServlet {
    // 定义一个CloseableHttpClient
    CloseableHttpClient build = null;
    // 定义响应接收对象
    CloseableHttpResponse res = null;
    @Override
    public void init() throws ServletException {
        super.init();
        //初始化对象
        build = HttpClientBuilder.create().build();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        response.setContentType("text/html;charset=utf-8");
        // 定义天气接口Api的Url
        String url = "https://devapi.heweather.net/v7/weather/now?location=xxx&key=xxx";
        // 定义请求
        HttpGet httpGet = new HttpGet(url);
        // 获取查询结果
        res = build.execute(httpGet);
        // 获取到响应状态
//        int code = res.getCode();
//        // 请求成功
//        if (code == 200){
//            HttpEntity responseEntity = res.getEntity();
//            String res = "";
//            try {
//                res = EntityUtils.toString(responseEntity);
//                JSONObject jsonObject = JSON.parseObject(res);
//                WeatherQueryResultByLocationAndNow object = JSONObject.toJavaObject(jsonObject, WeatherQueryResultByLocationAndNow.class);
//                request.setAttribute("object",object);
//                request.getRequestDispatcher("weather_info.jsp").forward(request,response);
//            } catch (ParseException e) {
//                e.printStackTrace();
//            }
//        }else {
//            response.getWriter().write("600:请求出错");
//        }
        HttpEntity responseEntity = res.getEntity();
            String res = "";
        res = EntityUtils.toString(responseEntity);
        JSONObject jsonObject = JSON.parseObject(res);
        WeatherQueryResultByLocationAndNow object = JSONObject.toJavaObject(jsonObject, WeatherQueryResultByLocationAndNow.class);
        request.setAttribute("object",object);
        request.getRequestDispatcher("weather.jsp").forward(request,response);

    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("utf-8");
        this.doPost(request, response);
    }
}


