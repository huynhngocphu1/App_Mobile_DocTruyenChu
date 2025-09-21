package com.example.huynhngocphu_doan.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.huynhngocphu_doan.R;
import com.example.huynhngocphu_doan.databinding.ActivityIntroBinding;

public class IntroActivity extends baseActivity {
    ActivityIntroBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityIntroBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        goInSide();
        goSetVeriable();
    }
    private void goSetVeriable() {
        if(myAuth.getCurrentUser() != null){
            startActivity(new Intent(IntroActivity.this,MainActivity.class));
            finishAffinity();
        }
    }

    private void goInSide() {
        binding.btnGoLogInIntro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(IntroActivity.this,LoginActivity.class));
                finish();
            }
        });
        binding.btnGoSinhUpIntro.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(IntroActivity.this, SignUpActivity.class));
                finish();
            }
        });
    }
}