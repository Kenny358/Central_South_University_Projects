package model;

public class Usedata {
    private Integer uid;
    private String Name;
    private String password;
    private String phone;
    private String address;


    public Usedata(Integer uid, String name, String password, String phone, String address) {
        this.uid = uid;
        Name = name;
        this.password = password;
        this.phone = phone;
        this.address = address;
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
