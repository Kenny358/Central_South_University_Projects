package db;

public class qrinfordb {
    private int id;
    private String name;
    private String tel;
    private String address;
    private String kinds;
    private String state;
    private String permission;

    public qrinfordb(int id, String name, String tel, String address, String kinds, String state, String permission) {
        this.id = id;
        this.name = name;
        this.tel = tel;
        this.address = address;
        this.kinds = kinds;
        this.state = state;
        this.permission = permission;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getKinds() {
        return kinds;
    }

    public void setKinds(String kinds) {
        this.kinds = kinds;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPermission() {
        return permission;
    }

    public void setPermission(String permission) {
        this.permission = permission;
    }
}
