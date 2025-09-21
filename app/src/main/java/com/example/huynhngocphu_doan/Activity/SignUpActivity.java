package com.example.huynhngocphu_doan.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.huynhngocphu_doan.R;
import com.example.huynhngocphu_doan.databinding.ActivitySignUpBinding;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.firestore.DocumentReference;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class SignUpActivity extends baseActivity {
    ActivitySignUpBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivitySignUpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        goApp();
        toLogin();
    }

    private void goApp() {
        binding.btnSighUp.setOnClickListener(v -> {
            String NameAcc = binding.edtSignUpNameACC.getText().toString().trim();
            String PassWord = binding.edtSighPass.getText().toString().trim();
            String Email = binding.edtSignUpName.getText().toString().trim();
            String PhoneNumber = binding.edtSighphone.getText().toString().trim();
            Boolean Power = false;
            if (TextUtils.isEmpty(NameAcc)){
                binding.edtSignUpNameACC.setError("Tài khoản còn trống.");
                return;
            }

            if (TextUtils.isEmpty(PassWord)){
                binding.edtSighPass.setError("Mật khẩu còn trống");
                return;
            }
            if (TextUtils.isEmpty(Email)){
                binding.edtSignUpName.setError("Email còn trống");
                return;
            }
            if (PassWord.length()<=6){
                binding.edtSighPass.setError("Mật khẩu phải trên 6 ký tự");
                return;
            }
            // xuli
            myAuth.createUserWithEmailAndPassword(Email,PassWord).addOnCompleteListener(SignUpActivity.this, task -> {
                if(task.isComplete()){
                    Log.i(TAG, "onComplete: ");
                    startActivity(new Intent(SignUpActivity.this, LoginActivity.class));
                } else {
                    Log.i(TAG, "failure: " + task.getException());
                    Toast.makeText(SignUpActivity.this, "Đăng nhập thất bại", Toast.LENGTH_SHORT).show();
                }
                if (task.isSuccessful()){
                    String UserId = myAuth.getCurrentUser().getUid();;
                    DocumentReference documentReference = database.collection("Users").document(UserId);
                    Map<String,Object> user = new HashMap<>();
                    user.put("AccName",NameAcc);
                    user.put("PassWord",PassWord);
                    user.put("Email",Email);
                    user.put("Power",Power);
                    user.put("PhoneNumber",PhoneNumber);
                    user.put("favourite",new ArrayList<>());
                    documentReference.set(user).addOnSuccessListener(new OnSuccessListener<Void>() {
                        @Override
                        public void onSuccess(Void unused) {
                            Log.d(TAG, "onSuccess: " + UserId);
                        }
                    });
                }
            });
        });
    }

    private void toLogin() {
        binding.btnLoginFromSinUp.setOnClickListener(v -> {
            Intent intent = new Intent(SignUpActivity.this, LoginActivity.class);
            startActivity(intent);
        });
    }
}