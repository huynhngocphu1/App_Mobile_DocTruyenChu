package com.example.huynhngocphu_doan.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.huynhngocphu_doan.R;
import com.example.huynhngocphu_doan.databinding.ActivityShowInFoUserBinding;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestoreException;

import java.util.Objects;

import kotlin.LateinitKt;

public class ShowInFoUserActivity extends baseActivity {
    ActivityShowInFoUserBinding binding;
    String UserId;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityShowInFoUserBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        setInfo();
        logOut();
        back();
    }

    private void logOut() {
        binding.btnLogOut.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(ShowInFoUserActivity.this,IntroActivity.class);
                startActivity(intent);
                finish();
            }
        });
    }

    private void back() {
        binding.btnBackFromShow.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }


    private void setInfo() {
        UserId = myAuth.getCurrentUser().getUid();
        DocumentReference documentReference = database.collection("Users").document(UserId);
        documentReference.addSnapshotListener(this, new EventListener<DocumentSnapshot>() {
            @Override
            public void onEvent(@Nullable DocumentSnapshot value, @Nullable FirebaseFirestoreException error) {
                if (value != null && Objects.requireNonNull(value) != null){
                    binding.txtNameAccFromShow.setText(value.getString("AccName"));
                   binding.txtEmailShow.setText(value.getString("Email"));
                   binding.txtSoDienThoai.setText(value.getString("PhoneNumber"));
               } else{
                    return;
              }
            }
        });
    }
}