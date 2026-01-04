package com.example.demo1.DaoImpl;

import com.example.demo1.Dao.UserDao;
import com.example.demo1.User.User;
import com.example.demo1.Utils.ConnectionUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;

public class DeliveryDaoImpl implements UserDao {

    @Override
    public User selectAll(){
        User user=null;

        //连接数据库JDBC
        //获取连接
        try {
            Connection connection= ConnectionUtils.getConn();//利用工具类获取数据库连接
            System.out.println(connection);
            System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(System.currentTimeMillis())+" [server]:数据库已连接!!!");//提示信息

            //sql操作
            String sql="select * from qr_delivery";
            PreparedStatement ps=connection.prepareStatement(sql);
            ResultSet rs=ps.executeQuery();

            if (rs.next()){
                user=new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));

            }
            return user;
        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try {
                ConnectionUtils.closeConn();//关闭数据库
            }catch (Exception e){
                e.printStackTrace();
            }
        }
        return null;
    }

    //根据用户名寻找密码
    @Override
    public User getpasswordByusername(String username){
        User user=null;

        //连接数据库
        try {
            Connection connection = ConnectionUtils.getConn();
            System.out.println(connection);
            System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(System.currentTimeMillis())+" [server]:数据库已连接！！！");
            //sql操作
            String sql="select password from qr_delivery where username=?";
            PreparedStatement ps=connection.prepareStatement(sql);
            ps.setString(1,username);
            ResultSet rs=ps.executeQuery();

            if (rs.next()){
                user=new User();
                user.setPassword(rs.getString("password"));
            }
            return user;

        }catch (Exception e){
            e.printStackTrace();
        }finally {
            try{
                ConnectionUtils.closeConn();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

    //注册
    @Override
    public Void register(String username,String password){
        User user=null;

        try{
            Connection connection = ConnectionUtils.getConn();
            System.out.println(connection);
            System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(System.currentTimeMillis())+" [server]:数据库已连接");
            //sql操作
            String sql = "insert into qr_delivery (username , password) value(?,?)";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1 , username);
            ps.setString(2 , password);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try{
                ConnectionUtils.closeConn();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return null;
    }

}
