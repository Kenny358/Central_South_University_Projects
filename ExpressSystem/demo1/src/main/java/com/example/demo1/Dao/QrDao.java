package com.example.demo1.Dao;

import com.example.demo1.User.Qr;

import java.util.List;

public interface QrDao {
    //创建qr信息
    public Qr createQR(String name,String tel,String address,String kinds);

    //获取用户登录信息
    public Qr getQrinforpermission(int id,String username);

    //获取对应的qr信息
    public Qr getQrinfor(int id);

    //申请更新qr信息请求
    public void updateQrpermission(int id,String username);

    //获取所有id
    public List<Qr> selectAllid();

    //获取对应id的信息
    public Qr getqrinforByid(int id);

    //更新qr状态
    public void updateQrstate(int id,String newstate);

}
