package com.example.demo1.Dao;

import com.example.demo1.User.User;

public interface UserDao {
    //获取所有用户信息
    public User selectAll();

    //根据用户名获取密码（用于验证信息）
    public User getpasswordByusername(String username);

    //注册用户
    public Void register(String username,String password);



}
