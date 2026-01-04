package model;

public class Usedata {
    private Integer uid;
    private String Name;
    private String password;
    private String phone;
    private String address;
    private String e1;
    private String e2;
    private String e3;
    private String e4;
    private String e5;
    private String headimg;

    public String getHeadimg() {
        return headimg;
    }

    public void setHeadimg(String headimg) {
        this.headimg = headimg;
    }

    public String getE1() {
        return e1;
    }

    public void setE1(String e1) {
        this.e1 = e1;
    }

    public String getE2() {
        return e2;
    }

    public void setE2(String e2) {
        this.e2 = e2;
    }

    public String getE3() {
        return e3;
    }

    public void setE3(String e3) {
        this.e3 = e3;
    }

    public String getE4() {
        return e4;
    }

    public void setE4(String e4) {
        this.e4 = e4;
    }

    public String getE5() {
        return e5;
    }

    public void setE5(String e5) {
        this.e5 = e5;
    }


//    public Usedata(Integer uid, String name, String password, String phone, String address, String e1, String e2, String e3, String e4, String e5) {
//        this.uid = uid;
//        Name = name;
//        this.password = password;
//        this.phone = phone;
//        this.address = address;
//        this.e1 = e1;
//        this.e2 = e2;
//        this.e3 = e3;
//        this.e4 = e4;
//        this.e5 = e5;
//    }


    public Usedata(Integer uid, String name, String password, String phone, String address, String e1, String e2, String e3, String e4, String e5, String headimg) {
        this.uid = uid;
        Name = name;
        this.password = password;
        this.phone = phone;
        this.address = address;
        this.e1 = e1;
        this.e2 = e2;
        this.e3 = e3;
        this.e4 = e4;
        this.e5 = e5;
        this.headimg = headimg;
    }

    public Usedata(String name, String password) {
        Name = name;
        this.password = password;
    }

    public Integer getUid() {
        return uid;
    }

    public void setUid(Integer uid) {
        this.uid = uid;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
