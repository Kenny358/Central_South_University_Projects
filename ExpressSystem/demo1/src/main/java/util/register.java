package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class register {
    String drv="com.mysql.cj.jdbc.Driver";
    String url="jdbc:mysql://localhost:3306/web001?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true";
    String usr="root";
    String pwd="zzy1056030508";

    public boolean userregister(String id,String password,String email){
        boolean b=false;

        String sql="select * from web001.ulogin where uname='"+id+"'";
        try{
            Class.forName(drv);
            Connection conn= DriverManager.getConnection(url,usr,pwd);
            Statement stm=conn.createStatement();
            ResultSet rs=stm.executeQuery(sql);

            if (!rs.next()){
                sql="insert into web001.ulogin(uname,password,email) values ('"+id+"','"+password+"','"+email+"')";
                stm.execute(sql);
                b=true;
            }

            rs.close();
            stm.close();
            conn.close();
        }catch (Exception e){
            e.printStackTrace();
            System.out.println(e);
        }

        if (b){
            return true;
        }else {
            return false;
        }

    }



}
