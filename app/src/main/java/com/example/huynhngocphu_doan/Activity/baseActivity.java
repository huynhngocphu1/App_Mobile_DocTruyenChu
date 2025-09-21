package com.example.huynhngocphu_doan.Activity;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.huynhngocphu_doan.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class baseActivity extends AppCompatActivity {
    FirebaseAuth myAuth;
    FirebaseFirestore database;
    public String TAG="uilover";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_base);
        database = FirebaseFirestore.getInstance();
        myAuth = FirebaseAuth.getInstance();

    }
}