package com.example.campuinformationapp;

import android.os.Bundle;
import android.widget.Toast;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.google.android.material.chip.ChipGroup;

import org.json.JSONException;
import org.json.JSONObject;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.material.textfield.TextInputEditText;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    private RecyclerView rvCampus;
    private CampusAdapter adapter;
    private ArrayList<CampusItem> campusList;
    private ArrayList<CampusItem> originalCampusList;
    private ChipGroup chipGroupKategori;

    private static final String URL_API = "http://10.0.2.2:8000/api/kampus";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        rvCampus = findViewById(R.id.rv_campus);
        chipGroupKategori = findViewById(R.id.chipGroupKategori);

        TextView tvPengumuman = findViewById(R.id.tv_pengumuman_berjalan);
        tvPengumuman.setSelected(true);

        android.widget.ImageView btnAbout = findViewById(R.id.btn_about);
        btnAbout.setOnClickListener(v -> {
            android.content.Intent intent = new android.content.Intent(MainActivity.this, AboutActivity.class);
            startActivity(intent);
        });

        TextInputEditText etSearch = findViewById(R.id.et_search);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                searchFilter(s.toString());
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        rvCampus.setHasFixedSize(true);
        rvCampus.setLayoutManager(new LinearLayoutManager(this));

        campusList = new ArrayList<>();
        originalCampusList = new ArrayList<>();
        adapter = new CampusAdapter(campusList, this);
        rvCampus.setAdapter(adapter);

        loadDataFromAPI();

        chipGroupKategori.setOnCheckedStateChangeListener((group, checkedIds) -> {
            if (checkedIds.isEmpty()) return;

            int checkedId = checkedIds.get(0);
            if (checkedId == R.id.chip_semua) {
                filterData("Semua");
            } else if (checkedId == R.id.chip_fakultas) {
                filterData("Fakultas");
            } else if (checkedId == R.id.chip_lembaga) {
                filterData("Lembaga");
            } else if (checkedId == R.id.chip_unit) {
                filterData("Unit");
            }
        });
    }

    private void filterData(String kategori) {
        campusList.clear();
        if (kategori.equals("Semua")) {
            campusList.addAll(originalCampusList);
        } else {
            for (CampusItem item : originalCampusList) {
                if (item.getKategori().equalsIgnoreCase(kategori)) {
                    campusList.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void searchFilter(String text) {
        campusList.clear();
        if (text.isEmpty()) {
            chipGroupKategori.check(R.id.chip_semua);
            campusList.addAll(originalCampusList);
        } else {
            text = text.toLowerCase();
            for (CampusItem item : originalCampusList) {
                if (item.getNama().toLowerCase().contains(text)) {
                    campusList.add(item);
                }
            }
        }
        adapter.notifyDataSetChanged();
    }

    private void loadDataFromAPI() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(Request.Method.GET, URL_API, null,
                response -> {
                    try {
                        originalCampusList.clear();
                        campusList.clear();

                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);
                            double lat = obj.optDouble("latitude", 0.0);
                            double lng = obj.optDouble("longitude", 0.0);

                            CampusItem item = new CampusItem(
                                    obj.getString("nama"),
                                    obj.getString("kategori"),
                                    obj.getString("deskripsi"),
                                    obj.getString("gambarUrl"),
                                    lat,
                                    lng
                            );
                            originalCampusList.add(item);
                            campusList.add(item);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(MainActivity.this, "Error parsing data JSON", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Toast.makeText(MainActivity.this, "Gagal koneksi ke API. Pastikan server berjalan!", Toast.LENGTH_LONG).show();
                }
        );

        queue.add(jsonArrayRequest);
    }
}