import db.Database;
import db.managerdb;
import model.Usedata;

import java.sql.SQLException;
import java.util.ArrayList;

public class test {
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        Database database=new Database();
        database.showConnect();
//        database.insert("张三","123456","10000000000","麓山南路");

//        ArrayList<Usedata> usedata=database.getAlluser();
//        System.out.println("总表里面共有："+usedata.size());
//        for (Usedata each:usedata){
//            System.out.println(each.getUid()+"-"+each.getName()+"-"+each.getPassword()+"-"+each.getPhone()+"-"+each.getAddress());
//        }
//        database.close();

//        Usedata usedata=database.getUser(1);
//        System.out.println(usedata.getUid()+usedata.getName());
//        database.close();

        managerdb usedata=database.login(1,"123456");
//        System.out.println(usedata);
        if (usedata==null){
            System.out.println("该用户不存在或者密码错误");
        }
        else {
            System.out.println("欢迎登录"+usedata.getUsername());
        }


    }
}
