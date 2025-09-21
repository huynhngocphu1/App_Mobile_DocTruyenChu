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

public class FacTruyenAdapter extends RecyclerView.Adapter<FacTruyenAdapter.viewholder> {
    ArrayList<Truyen> items;
    Context context;

    public FacTruyenAdapter(ArrayList<Truyen> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public FacTruyenAdapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_holder_fac_truyen,parent,false);
        return new viewholder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull FacTruyenAdapter.viewholder holder, int position) {
        holder.txtTitle.setText(items.get(position).getStoryTitle());
        holder.txtCate.setText("Thể loại: "+items.get(position).getStoryCate());
        Glide.with(context)
                .load(items.get(position).getImg())
                .transform(new CenterCrop(), new RoundedCorners(30))
                .into(holder.imgTruyenFac);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, DetailTruyenActivity.class);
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
        TextView txtTitle, txtCate;
        ImageView imgTruyenFac;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            txtTitle = itemView.findViewById(R.id.txtTilteTruyenFac);
            txtCate = itemView.findViewById(R.id.txtCateFac);
            imgTruyenFac = itemView.findViewById(R.id.imgTruyenFac);
        }
    }
}
