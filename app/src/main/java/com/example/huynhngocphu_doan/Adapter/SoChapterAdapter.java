package com.example.huynhngocphu_doan.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.huynhngocphu_doan.Activity.ReadContentActivity;
import com.example.huynhngocphu_doan.Domain.ChapterTruyen;
import com.example.huynhngocphu_doan.Domain.Truyen;
import com.example.huynhngocphu_doan.R;

import java.util.ArrayList;

public class SoChapterAdapter extends RecyclerView.Adapter<SoChapterAdapter.viewholder> {
    ArrayList<ChapterTruyen> items;
    Context context;

    public SoChapterAdapter(ArrayList<ChapterTruyen> items) {
        this.items = items;
    }

    @NonNull
    @Override
    public SoChapterAdapter.viewholder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        context = parent.getContext();
        View inflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_holder_chapter,parent,false);
        return new viewholder(inflate);
    }

    @Override
    public void onBindViewHolder(@NonNull SoChapterAdapter.viewholder holder, int position) {
        holder.txtChapter.setText(items.get(position).getChapter()+": ");
        holder.txtTilteChapter.setText(items.get(position).getChapterTitle());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(context, ReadContentActivity.class);
                intent.putExtra("object",items.get(position));
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return items.size();
    }

    public class viewholder extends RecyclerView.ViewHolder {
        TextView txtChapter,txtTilteChapter;
        public viewholder(@NonNull View itemView) {
            super(itemView);
            txtChapter = itemView.findViewById(R.id.txtChapter);
            txtTilteChapter = itemView.findViewById(R.id.txtTitleChapter);
        }
    }
}
