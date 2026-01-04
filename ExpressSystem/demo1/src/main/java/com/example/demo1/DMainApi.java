package com.example.demo1;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

@WebServlet(urlPatterns = "/getpackager")
public class DMainApi {
    private Map<String,Object> params = new HashMap<>();

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        String userID = request.getParameter("userID");

        // Your existing logic
        params.clear();
        params.put("id", "page");
        System.out.println("快递员登录");

        // Set the response content type
        response.setContentType("text/plain");

        // Get the PrintWriter object
        PrintWriter out = response.getWriter();

        // Return the response
        out.print("1");
    }
}
