package com.example.huynhngocphu_doan.Activity;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.example.huynhngocphu_doan.Domain.ChapterTruyen;
import com.example.huynhngocphu_doan.R;
import com.example.huynhngocphu_doan.databinding.ActivityReadContentBinding;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;

public class ReadContentActivity extends baseActivity {
    ActivityReadContentBinding binding;
    private ChapterTruyen object;
    private ChapterTruyen object1;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityReadContentBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getIntentExtra();
        setContent();
    }



    private void setContent() {
        binding.btnBackFromContent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
            binding.txtTitleChapterContent.setText("Chương "+ object.getChapter() + ": " + object.getChapterTitle());
            binding.txtBodyContent.setText(object.getChapterBody()+ "\n" );
    }
    private void getIntentExtra() {
        object = (ChapterTruyen) getIntent().getSerializableExtra("object");
        object1 = (ChapterTruyen) getIntent().getSerializableExtra("object1");
    }
}