package com.example.campuinformationapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.bumptech.glide.Glide;

public class DetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        ImageView imgDetail = findViewById(R.id.img_detail);
        TextView tvNama = findViewById(R.id.tv_detail_nama);
        TextView tvKategori = findViewById(R.id.tv_detail_kategori);
        TextView tvDeskripsi = findViewById(R.id.tv_detail_deskripsi);

        Button btnPeta = findViewById(R.id.btn_buka_peta);
        CampusItem item = (CampusItem) getIntent().getSerializableExtra("DATA_KAMPUS");

        com.google.android.material.button.MaterialButton btnHubungi = findViewById(R.id.btn_hubungi);

        btnHubungi.setOnClickListener(v -> {
            String noTelp = "0761562051";

            android.content.Intent intentTelepon = new android.content.Intent(android.content.Intent.ACTION_DIAL);
            intentTelepon.setData(android.net.Uri.parse("tel:" + noTelp));

            startActivity(intentTelepon);
        });

        if (item != null) {
            tvNama.setText(item.getNama());
            tvKategori.setText(item.getKategori());
            tvDeskripsi.setText(item.getDeskripsi());

            Glide.with(this)
                    .load(item.getGambarUrl())
                    .placeholder(R.drawable.ic_launcher_background)
                    .into(imgDetail);

            btnPeta.setOnClickListener(v -> {
                double lat = item.getLatitude();
                double lng = item.getLongitude();

                if (lat == 0.0 || lng == 0.0) {
                    Toast.makeText(DetailActivity.this, "Koordinat belum tersedia", Toast.LENGTH_SHORT).show();
                    return;
                }

                String geoUri = "geo:" + lat + "," + lng + "?q=" + lat + "," + lng + "(" + Uri.encode(item.getNama()) + ")";
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, Uri.parse(geoUri));
                mapIntent.setPackage("com.google.android.apps.maps");

                if (mapIntent.resolveActivity(getPackageManager()) != null) {
                    startActivity(mapIntent);
                } else {
                    String webUrl = "https://www.google.com/maps/search/?api=1&query=" + lat + "," + lng;
                    startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse(webUrl)));
                }
            });
        }
    }
}