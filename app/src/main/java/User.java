package com.example.lap36712247056;

public class User {

    //Attribute
    String UserName;
    String UserId;
    int dateofbirth;

    //Method
    void setUserName(String UserName){
        this.UserName = UserName;
        System.out.print("Name");
    }
    void setUserId(String UserId){
        this.UserId = UserId;
        System.out.print("UserId");
    }
    void dateofbirth(int dateofbirth){
        this.dateofbirth = dateofbirth;
        System.out.print("dateofbirth");
    }
}