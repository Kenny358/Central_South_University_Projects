package test;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/Androidtest")
public class AndroidRegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // 从请求中获取输入流并读取数据
        BufferedReader reader = new BufferedReader(new InputStreamReader(request.getInputStream()));
        StringBuilder requestBody = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            requestBody.append(line);
        }

        // 处理接收到的数据，例如在控制台打印
        System.out.println("Message received: " + requestBody.toString());

        // 可以在这里添加更多的处理逻辑，例如将数据存储到数据库，发送响应给Android应用等

        // 发送响应给Android应用（这里简单返回一个成功消息）
        response.getWriter().write("Message received successfully");
    }
}

