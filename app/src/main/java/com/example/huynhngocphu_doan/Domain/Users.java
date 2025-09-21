package com.example.huynhngocphu_doan.Domain;

public class Users {
    private String NameAcc;
    private String PassWord;
    private Boolean Power;

    public Users() {}

    public String getNameAcc() {
        return NameAcc;
    }

    public void setNameAcc(String nameAcc) {
        NameAcc = nameAcc;
    }

    public String getPassWord() {
        return PassWord;
    }

    public void setPassWord(String passWord) {
        PassWord = passWord;
    }

    public Boolean getPower() {
        return Power;
    }

    public void setPower(Boolean power) {
        Power = power;
    }
}
