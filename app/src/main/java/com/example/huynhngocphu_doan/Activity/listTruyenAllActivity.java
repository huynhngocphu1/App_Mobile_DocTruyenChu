package com.example.huynhngocphu_doan.Activity;

import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.huynhngocphu_doan.Adapter.ListTruyenAdapter;
import com.example.huynhngocphu_doan.Domain.Truyen;
import com.example.huynhngocphu_doan.R;
import com.example.huynhngocphu_doan.databinding.ActivityListTruyenAllBinding;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Objects;

public class listTruyenAllActivity extends baseActivity {
    ActivityListTruyenAllBinding binding;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityListTruyenAllBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        initListTruyen();
        goBack();
    }

    private void goBack() {
        binding.btnBackList.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void initListTruyen() {
        binding.progressBarListTruyenAc.setVisibility(View.VISIBLE);
        ArrayList<Truyen> list = new ArrayList<>();
        database.collection("story").orderBy("storyTitle", Query.Direction.ASCENDING)
                .addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        for (DocumentChange dc : Objects.requireNonNull(value).getDocumentChanges()){
                            list.add(dc.getDocument().toObject(Truyen.class));
                        }
                        if (list.size()>0){
                            binding.ViewListTruyenAc.setLayoutManager(new GridLayoutManager(listTruyenAllActivity.this,2));
                            RecyclerView.Adapter adapter = new ListTruyenAdapter(list);
                            binding.ViewListTruyenAc.setAdapter(adapter);
                        }
                        binding.progressBarListTruyenAc.setVisibility(View.GONE);
                    }
                });
    }
}