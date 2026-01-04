package com.example.myapplication.View.Delivery;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.myapplication.R;
import com.example.myapplication.Tool.ToastUtil;
import com.example.myapplication.Valuetouse;
import com.example.myapplication.View.Manager.Managerregister;
import com.example.myapplication.View.User.UserLoginActivity;
import com.example.myapplication.View.User.Userregister;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

public class Deliveryregister extends AppCompatActivity {
    private Button registerbtn;
    private EditText username , password;
    private TextView registerinfor;
    private String TAG = "Deliveryregister";

    public String basepath = new Valuetouse().basepath;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        //this.getSupportActionBar().setTitle("快递员注册");

        initView();
        buttondone();
    }

    void initView(){
        registerinfor = (TextView) findViewById(R.id.registerinfor);
        username = (EditText) findViewById(R.id.registername);
        password = (EditText) findViewById(R.id.registerpassword);
        registerbtn = (Button) findViewById(R.id.registerbtn);
    }

    void buttondone(){
        registerbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                final String usernamemsg = username.getText().toString();
                final String passwordmsg = password.getText().toString();

                //非空检验
                if ("".equals(usernamemsg) || "".equals(passwordmsg)){
                    ToastUtil toastUtil = new ToastUtil(Deliveryregister.this,"信息不能为空");
                    toastUtil.show(500);
                    return;
                }

                new Thread(new Runnable() {
                    @Override
                    public void run() {
                        register(usernamemsg , passwordmsg);
                    }
                }).start();
            }
        });
    }

    //todo:注册数据传输yi
    void register(String usernamemsg , String passwordmsg){
        //注册功能
        //通过网页来进行前后端数据交互，以json类型传输.
        String path = basepath + "/delivery/register?username=" + usernamemsg + "&password=" + passwordmsg;
        try {
            URL url = new URL(path);

            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");//获取服务器数据
            connection.setReadTimeout(10000);//设置读取超时的毫秒数
            connection.setConnectTimeout(10000);//设置连接超时的毫秒数

            if(connection.getResponseCode() == HttpURLConnection.HTTP_OK){
                InputStream in = connection.getInputStream();
                BufferedReader reader = new BufferedReader(new InputStreamReader(in));
                String result = reader.readLine();//读取服务器进行逻辑处理后页面显示的数据
                if(result.equals("success")){    //登陆成功，跳转到登录界面
                    registerinfor.setText("注册成功");
                    Log.i(TAG,"注册成功");
                    System.out.println("快递员注册成功");
                    Intent intent = new Intent(Deliveryregister.this, UserLoginActivity.class);
                    startActivity(intent); //跳转
                    finish();
                }else{
                    //若登录失败则展示失败信息
                    registerinfor.setText("注册失败");
                }
            }else{
                Log.i(TAG,"访问服务器失败");
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}

