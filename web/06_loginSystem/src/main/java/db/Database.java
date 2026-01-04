package db;

import model.Usedata;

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
    public void insert(String name,String pwd,String phone,String address) throws SQLException {
        PreparedStatement prep=con.prepareStatement("insert into web001.login values (null,?,?,?,?,null,null,null,null,null,null)");
        prep.setString(1,name);
        prep.setString(2,pwd);
        prep.setString(3,phone);
        prep.setString(4,address);
        prep.execute();
    }

    //更新数据
    public void update(int id,String pwd2,String phone,String address,String e1,String e2, String e3,String e4,String e5,String headimg) throws SQLException{
        PreparedStatement prep=con.prepareStatement("update web001.login set password=?,phone=?,address=?,e1=?,e2=?,e3=?,e4=?,e5=?,headimg=? where uid=?");
        prep.setString(1,pwd2);
        prep.setString(2,phone);
        prep.setString(3,address);
        prep.setString(4,e1);
        prep.setString(5,e2);
        prep.setString(6,e3);
        prep.setString(7,e4);
        prep.setString(8,e5);

        prep.setString(9,headimg);

        prep.setInt(10,id);
        prep.execute();
    }

    public void updateImg(int id,String headimg) throws SQLException{
        PreparedStatement prep=con.prepareStatement("update web001.login set headimg=? where uid=?");
        prep.setString(1,headimg);

        prep.execute();
    }

    //查询总表
    public ArrayList<Usedata> getAlluser() throws SQLException {
        ArrayList<Usedata> uselist=new ArrayList<Usedata>();
        PreparedStatement prep=con.prepareStatement("select * from web001.login");
        prep.execute();
        ResultSet resultSet=prep.executeQuery();
        while (resultSet.next()){
            int myid=resultSet.getInt("uid");
            String myname=resultSet.getString("Name");
            String mypwd=resultSet.getString("password");
            String myphone=resultSet.getString("phone");
            String myaddress=resultSet.getString("address");
            uselist.add(new Usedata(myid,myname,mypwd,myphone,myaddress,null,null,null,null,null,null));
        }
        return uselist;
    }

    //在表里查询数据
    public Usedata getUser(int id) throws SQLException{
        PreparedStatement prep=con.prepareStatement("select * from web001.login where uid=?");
        prep.setInt(1,id);
        prep.execute();
        ResultSet resultSet=prep.executeQuery();
        if (resultSet.next()){
            int myid=resultSet.getInt("uid");
            String myname=resultSet.getString("Name");
            String mypwd=resultSet.getString("password");
            String myphone=resultSet.getString("phone");
            String myaddress=resultSet.getString("address");
            String mye1=resultSet.getString("e1");
            String mye2=resultSet.getString("e2");
            String mye3=resultSet.getString("e3");
            String mye4=resultSet.getString("e4");
            String mye5=resultSet.getString("e5");
            String myimg=resultSet.getString("headimg");//头像

            return new Usedata(myid,myname,mypwd,myphone,myaddress,mye1,mye2,mye3,mye4,mye5,myimg);
        }
        return null;
    }

    //登录方法
    public Usedata login(int uid,String pwd) throws SQLException {
        PreparedStatement prep=con.prepareStatement("select web001.login.password from web001.login where uid=?");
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
