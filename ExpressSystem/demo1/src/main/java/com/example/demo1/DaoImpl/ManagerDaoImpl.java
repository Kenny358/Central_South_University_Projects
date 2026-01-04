package com.example.demo1.DaoImpl;

import com.example.demo1.Dao.UserDao;
import com.example.demo1.User.User;
import com.example.demo1.Utils.ConnectionUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;

public class ManagerDaoImpl implements UserDao {

    @Override
    public User selectAll(){
        User user=null;

        //连接数据库
        try{
            Connection connection = ConnectionUtils.getConn();
            System.out.println(connection);
            System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(System.currentTimeMillis())+" [server]:数据库已连接-manager-selectall！");
            //sql操作
            String sql = "select * from qr_manager";
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setPassword(rs.getString("password"));
            }
            return user;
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

    @Override
    public User getpasswordByusername(String username) {
        User user = null;
        try{
            Connection connection = ConnectionUtils.getConn();
            System.out.println(connection);
            System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(System.currentTimeMillis())+" [server]:数据库已连接-manager-selectpassword!");
            //sql操作
            String sql = "select password from qr_manager where username = ?";
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1 , username);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                user = new User();
                user.setPassword(rs.getString("password"));
            }
            return user;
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

    @Override
    public Void register(String username, String password) {
        User user = null;
        try{
            Connection connection = ConnectionUtils.getConn();
            System.out.println(connection);
            System.out.println(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(System.currentTimeMillis())+" [server]:数据库已连接-管理员注册！");
            //sql操作
            String sql = "insert into qr_manager (username , password) value(?,?)";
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
