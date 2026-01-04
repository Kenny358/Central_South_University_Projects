package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class userlogin {
    String drv="com.mysql.cj.jdbc.Driver";
    String url="jdbc:mysql://localhost:3306/web001?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true";
    String usr="root";
    String pwd="zzy1056030508";

    public boolean isuserlogin(String id,String password){
        boolean isVaild=false;

        String sql="select * from web001.ulogin where uname='"+id+"' and password='"+password+"'";
        try {
            Class.forName(drv);
            Connection conn= DriverManager.getConnection(url,usr,pwd);
            Statement stm=conn.createStatement();
            ResultSet rs=stm.executeQuery(sql);

            if(rs.next()){
                isVaild=true;
            }

            rs.close();
            stm.close();
            conn.close();
        }catch (Exception e){
            e.printStackTrace();
            System.out.println(e);
        }
        if (isVaild){
            //判断用户名以及密码是否与设定相符
            return true;
        }else {
            return false;
        }
    }
}
