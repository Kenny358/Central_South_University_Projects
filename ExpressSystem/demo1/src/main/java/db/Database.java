package db;

import java.sql.*;
import java.util.ArrayList;

public class Database {
    Connection con=null;
    public Database() throws ClassNotFoundException, SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");//注册驱动
        this.con= DriverManager.getConnection("jdbc:mysql://localhost:3306/web001?serverTimezone=UTC&useSSL=false&allowPublicKeyRetrieval=true","root","xxx");

        //测试
        //System.out.println(con);
    }

    //展示是否连接成功
    public void showConnect(){
        if (con==null){
            System.out.println("数据库连接失败");
        }
        else{
            System.out.println("数据库连接成功！");
        }
    }

    //关闭数据库
    public void close() throws SQLException{
        con.close();
    }

    //插入数据
    public void insert(String name,String pwd) throws SQLException {
        PreparedStatement prep=con.prepareStatement("insert into web001.qr_manager values (null,?,?)");
        prep.setString(1,name);
        prep.setString(2,pwd);
        prep.execute();
    }

    //更新数据
    public void update(int id,String name,String phone,String address,String kinds,String state,String permission) throws SQLException{
        PreparedStatement prep=con.prepareStatement("update web001.qr_qrinfor set name=?,tel=?,address=?,kinds=?,state=?,permission=? where id=?");
        prep.setString(1,name);
        prep.setString(2,phone);
        prep.setString(3,address);
        prep.setString(4,kinds);
        prep.setString(5,state);
        prep.setString(6,permission);
        prep.setInt(7,id);

        prep.execute();
    }

    public void updateImg(int id,String headimg) throws SQLException{
        PreparedStatement prep=con.prepareStatement("update web001.qrmanager set headimg=? where uid=?");
        prep.setString(1,headimg);

        prep.execute();
    }

    //查询总表
    public ArrayList<managerdb> getAlluserold() throws SQLException {
        ArrayList<managerdb> uselist=new ArrayList<managerdb>();
        PreparedStatement prep=con.prepareStatement("select * from web001.qr_manager");
        prep.execute();
        ResultSet resultSet=prep.executeQuery();
        while (resultSet.next()){
            int myid=resultSet.getInt("id");
            String myname=resultSet.getString("username");
            String mypwd=resultSet.getString("password");
            uselist.add(new managerdb(myid,myname,mypwd));
        }
        return uselist;
    }

    //todo
    //查询总表
    public ArrayList<qrinfordb> getAlluser() throws SQLException {
        ArrayList<qrinfordb> uselist=new ArrayList<qrinfordb>();
        PreparedStatement prep=con.prepareStatement("select * from web001.qr_qrinfor");
        prep.execute();
        ResultSet resultSet=prep.executeQuery();
        while (resultSet.next()){
            int myid=resultSet.getInt("id");
            String myname=resultSet.getString("name");
            String mytel=resultSet.getString("tel");
            String myaddress=resultSet.getString("address");
            String mykinds=resultSet.getString("kinds");
            String mystate=resultSet.getString("state");
            String myper=resultSet.getString("permission");
            uselist.add(new qrinfordb(myid,myname,mytel,myaddress,mykinds,mystate,myper));
        }
        return uselist;
    }

    //在表里查询数据
    public managerdb getUser(int id) throws SQLException{
        PreparedStatement prep=con.prepareStatement("select * from web001.qr_manager where id=?");
        prep.setInt(1,id);
        prep.execute();
        ResultSet resultSet=prep.executeQuery();
        if (resultSet.next()){
            int myid=resultSet.getInt("id");
            String myname=resultSet.getString("username");
            String mypwd=resultSet.getString("password");

            return new managerdb(myid,myname,mypwd);
        }
        return null;
    }

    //登录方法
    public managerdb login(int uid, String pwd) throws SQLException {
        PreparedStatement prep=con.prepareStatement("select web001.qr_manager.password from web001.qr_manager where id=?");
        prep.setInt(1,uid);
        prep.execute();
        ResultSet resultSet=prep.executeQuery();
        if (resultSet.next()){
            String mypwd=resultSet.getString("password");
            if (pwd.equals(mypwd)){
                return getUser(uid);
            }
            else {
                return null;
            }
        }
        else {
            return null;
        }
    }
}
