package profile;

public class Person {
    private String name;//姓名
    private String phone;//电话
    private String bio;

//    public Person(String name, String phone, String bio) {
//        this.name = name;
//        this.phone = phone;
//        this.bio = bio;
//    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getBio() {
        return bio;
    }

    public void setBio(String bio) {
        this.bio = bio;
    }
}
