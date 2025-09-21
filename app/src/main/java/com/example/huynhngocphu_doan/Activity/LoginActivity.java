package com.example.huynhngocphu_doan.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.example.huynhngocphu_doan.databinding.ActivityLoginBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestoreException;

public class LoginActivity extends baseActivity {
    ActivityLoginBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        goSetVeriable();
        goApp();
        goSignUp();
    }

    private void goSetVeriable() {
        if(myAuth.getCurrentUser() != null){
            startActivity(new Intent(LoginActivity.this,MainActivity.class));
            finishAffinity();
        }
    }

    private void goSignUp() {
        binding.btnSighUpFromLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(LoginActivity.this, SignUpActivity.class);
                startActivity(intent);
            }
        });
    }


    private void goApp() {
        binding.btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String NameAcc = binding.edtLoginName.getText().toString().trim();
                String PassWord = binding.edtLoginPass.getText().toString().trim();
                if (TextUtils.isEmpty(NameAcc)){
                    binding.edtLoginName.setError("Tài khoản còn trống.");
                    return;
                }

                if (TextUtils.isEmpty(PassWord)){
                    binding.edtLoginPass.setError("Mật khẩu còn trống");
                    return;
                }
                if(!NameAcc.isEmpty() && !PassWord.isEmpty()){
                    myAuth.signInWithEmailAndPassword(NameAcc,PassWord).addOnCompleteListener(LoginActivity.this, new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {
                            if (task.isSuccessful()){
                                Intent intent = new Intent(LoginActivity.this,MainActivity.class);
                                startActivity(intent);
                                finishAffinity();
                            } else {
                                Toast.makeText(LoginActivity.this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });

                }
            }
        });

    }
}