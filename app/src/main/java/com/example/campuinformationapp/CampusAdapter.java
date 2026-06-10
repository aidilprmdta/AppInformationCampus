package com.example.campuinformationapp;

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

import java.util.ArrayList;

public class CampusAdapter extends RecyclerView.Adapter<CampusAdapter.ListViewHolder> {
    private ArrayList<CampusItem> listCampus;
    private Context context;

    public CampusAdapter(ArrayList<CampusItem> listCampus, Context context) {
        this.listCampus = listCampus;
        this.context = context;
    }

    @NonNull
    @Override
    public ListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_campus, parent, false);
        return new ListViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ListViewHolder holder, int position) {
        CampusItem campus = listCampus.get(position);

        holder.tvNama.setText(campus.getNama());
        holder.tvKategori.setText(campus.getKategori());

        Glide.with(holder.itemView.getContext())
                .load(campus.getGambarUrl())
                .placeholder(R.drawable.ic_launcher_background)
                .into(holder.imgPhoto);

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, DetailActivity.class);
            intent.putExtra("DATA_KAMPUS", campus);
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return listCampus.size();
    }

    public static class ListViewHolder extends RecyclerView.ViewHolder {
        ImageView imgPhoto;
        TextView tvNama, tvKategori;

        public ListViewHolder(@NonNull View itemView) {
            super(itemView);
            imgPhoto = itemView.findViewById(R.id.img_item_campus);
            tvNama = itemView.findViewById(R.id.tv_item_nama);
            tvKategori = itemView.findViewById(R.id.tv_item_kategori);
        }
    }
}