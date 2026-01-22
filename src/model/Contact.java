package model;

public class Contact {
    private String name;
    private String position;
    private String bornData;
    private String phoneNumber;
    private String Email;

    public Contact(String name, String position, String bornData, String phoneNumber, String email) {
        this.name = name;
        this.position = position;
        this.bornData = bornData;
        this.phoneNumber = phoneNumber;
        Email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getBornData() {
        return bornData;
    }

    public void setBornData(String bornData) {
        this.bornData = bornData;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return Email;
    }

    public void setEmail(String email) {
        Email = email;
    }
}
