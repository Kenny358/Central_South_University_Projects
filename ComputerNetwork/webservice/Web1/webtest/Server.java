package webtest;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * @author Joker
 * 类说明
 */
public class Server {

    //WEB_ROOT是服务器的根目录
    public static final String WEB_ROOT ="D:\\idea\\Web1\\webtest";

    //关闭的命令
    private static final String SHUTDOWN_COMMAND= "/SHUTDOWN";


    public void await(){
        ServerSocket serverSocket = null;
        int port = 8080;//端口号
        try {
            //设置ip地址：本机地址
            serverSocket = new ServerSocket(port,1,InetAddress.getByName("127.0.0.1"));
            while(true)
            {
                try {
                    Socket socket = null;
                    InputStream input = null;
                    OutputStream output = null;
                    socket = serverSocket.accept();
                    input = socket.getInputStream();
                    output = socket.getOutputStream();
                    //封装request请求
                    Request request = new Request(input);
                    request.parse();
                    //封装response对象
                    Response response = new Response(output);
                    response.setRequest(request);
                    response.sendStaticResource();
                    socket.close();
                } catch (Exception e) {
                    // TODO Auto-generated catch block
                    e.printStackTrace();
                    continue;
                }
            }
        } catch (Exception e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        // TODO Auto-generated method stub
        Server server = new Server();
        server.await();
    }
}

