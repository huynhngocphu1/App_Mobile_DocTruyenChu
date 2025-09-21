package com.example.huynhngocphu_doan.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.bumptech.glide.load.resource.bitmap.RoundedCorners;
import com.example.huynhngocphu_doan.Activity.DetailTruyenActivity;
import com.example.huynhngocphu_doan.Domain.Truyen;
import com.example.huynhngocphu_doan.R;

import java.util.ArrayList;

public class BestTruyenAdapter extends RecyclerView.Adapter<BestTruyenAdapter.viewholder> {
    ArrayList<Truyen> items;
    Context context;

    public BestTruyenAdapter(ArrayList<Truyen> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public BestTruyenAdapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_holder_best_truyen,parent,false);
        return new viewholder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull BestTruyenAdapter.viewholder holder, int position) {
        holder.txtTitle.setText(items.get(position).getStoryTitle());
        holder.txtTheLoai.setText("Thể loại: " + items.get(position).getStoryCate());
        Glide.with(context)
                .load(items.get(position).getImg())
                .transform(new CenterCrop(), new RoundedCorners(30))
                .into(holder.imgTruyen);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context,DetailTruyenActivity.class);
                intent.putExtra("object",items.get(position));
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class viewholder extends RecyclerView.ViewHolder{
        TextView txtTitle,txtTheLoai;
        ImageView imgTruyen;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTitle);
            txtTheLoai = itemView.findViewById(R.id.txtCate);
            imgTruyen = itemView.findViewById(R.id.imgTruyen);
        }
    }
}
