package com.example.huynhngocphu_doan.Activity;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.example.huynhngocphu_doan.Adapter.SoChapterAdapter;
import com.example.huynhngocphu_doan.Domain.ChapterTruyen;
import com.example.huynhngocphu_doan.Domain.Truyen;
import com.example.huynhngocphu_doan.databinding.ActivityDetailTruyenBinding;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.DocumentChange;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.EventListener;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.Objects;

public class DetailTruyenActivity extends baseActivity {
    ActivityDetailTruyenBinding binding;
    Boolean check=false;
    ArrayList<ChapterTruyen> list1 = new ArrayList<>();
    private Truyen object;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityDetailTruyenBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        getintentExtra();
        setVariable();
        setViewFollow();
        funtcionFollow();
        setChapter();
        funcitonFirts();
    }

    private void funcitonFirts() {
        String documentID = object.getStoryTitle();
        binding.btnDocTuDau.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                  database.collection("story").document(documentID).collection("Chapter")
                        .orderBy("Chapter", Query.Direction.ASCENDING).limit(1)
                        .get().addOnSuccessListener(new OnSuccessListener<QuerySnapshot>() {
                            @Override
                            public void onSuccess(QuerySnapshot queryDocumentSnapshots) {
                                if (!queryDocumentSnapshots.isEmpty()){
                                    for (QueryDocumentSnapshot document : queryDocumentSnapshots){
                                            list1.add(document.toObject(ChapterTruyen.class));
                                    }
                                    Intent intent = new Intent(DetailTruyenActivity.this, ReadContentActivity.class);
                                    intent.putExtra("object",list1.get(0));
                                    startActivity(intent);
                                }
                            }
                        });
            }
        });
    }

    private void setChapter() {
        ArrayList<ChapterTruyen> list = new ArrayList<>();
        String documentID = object.getStoryTitle();
       Query query =  database.collection("story").document(documentID).collection("Chapter").orderBy("Chapter", Query.Direction.ASCENDING);
                query.addSnapshotListener(new EventListener<QuerySnapshot>() {
                    @Override
                    public void onEvent(@Nullable QuerySnapshot value, @Nullable FirebaseFirestoreException error) {
                        if (value != null && Objects.requireNonNull(value) != null){
                            for (DocumentChange dc : Objects.requireNonNull(value).getDocumentChanges()){
                                list.add(dc.getDocument().toObject(ChapterTruyen.class));
                            }
                        } else return;;
                        if (list.size()>0){
                            binding.lvChapter.setLayoutManager(new GridLayoutManager(DetailTruyenActivity.this,1));
                            RecyclerView.Adapter adapter = new SoChapterAdapter(list);
                            binding.lvChapter.setAdapter(adapter);
                        }
                    }
                });

    }

    private void setViewFollow() {
        String UserId = myAuth.getCurrentUser().getUid();
        DocumentReference docRef = database.collection("Users").document(UserId);
        String check1 = "[" + object.getStoryID() + "]";
        docRef.get().addOnSuccessListener(new OnSuccessListener<DocumentSnapshot>() {
            @Override
            public void onSuccess(DocumentSnapshot documentSnapshot) {
                if (documentSnapshot.exists()){
                    ArrayList favouriteList = (ArrayList) documentSnapshot.get("favourite");
                        for (int i=0;i<favouriteList.size();i++){
                            if (favouriteList.get(i).toString().equals(object.getStoryID().toString())){
                                binding.btnLike.setText("Đã theo dõi");
                                check=true;
                                binding.btnLike.setBackgroundColor(Color.parseColor("#8bc34a"));
                                return;
                            } else {
                                binding.btnLike.setText("Theo Dõi");
                                check=false;
                                binding.btnLike.setBackgroundColor(Color.parseColor("#ff3860"));
                            }
                        }
                    }
                }
        });
    }

    private void funtcionFollow() {
        String UserId = myAuth.getCurrentUser().getUid();
        DocumentReference documentReference = database.collection("Users").document(UserId);
        ArrayList user = new ArrayList<>();
        binding.btnLike.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                check = !check;
                if (check==true){
                    binding.btnLike.setText("Đã theo dõi");
                    documentReference.update("favourite", FieldValue.arrayUnion(object.getStoryID()));
                    binding.btnLike.setBackgroundColor(Color.parseColor("#8bc34a"));
                } else if (check==false){
                    binding.btnLike.setText("Theo dõi");
                    documentReference.update("favourite", FieldValue.arrayRemove(object.getStoryID()));
                    binding.btnLike.setBackgroundColor(Color.parseColor("#ff3860"));
                }
            }
        });
    }

    private void setVariable() {
        binding.btnBackDetail.setOnClickListener(v -> finish());
        Glide.with(DetailTruyenActivity.this)
                .load(object.getImg())
                .into(binding.imgTruyenDetail);
        binding.txtTitleDetail.setText(object.getStoryTitle());
        binding.txtCateDetail.setText("Thể loại: "+object.getStoryCate());
        binding.txtDescription.setText(object.getDescription() + "\n");
    }

    private void getintentExtra() {
        object = (Truyen) getIntent().getSerializableExtra("object");
    }
}