package com.example.folklap3;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    public static void main(String[] args){
        Note note1 = new Note();
        //Attribute
        note1.title = "OOP homework";
        note1.context = "";
        note1.createdDate = "";
        //Method
        note1.getSummary();

        Note note2 = new Note();
        //Attribute
        note2.title = "OOP homework";
        note2.context = "";
        note2.createdDate = "";
        //Method
        note2.getSummary();

        User user1 = new User();
        //Attribute
        user1.UserName = "OOP hamework";
        user1.UserId = "";
        user1.dateofbirth = 5;
        //Method
        user1.setUserName("");

        User user2 = new User();
        //Attribute
        user2.UserName = "OOP hamework";
        user2.UserId = "";
        user2.dateofbirth = 5;
        //Method
        user2.setUserName("");
    }
}