package com.example.de_on3;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.de_on3.api.ApiService;
import com.google.gson.annotations.SerializedName;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class WeatherActivity extends AppCompatActivity {

    private RecyclerView rv;
    private WeatherAdapter adapter;
    private List<Weather> list = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);

        rv = findViewById(R.id.rvWeather);
        rv.setLayoutManager(new LinearLayoutManager(this));
        adapter = new WeatherAdapter(list);
        rv.setAdapter(adapter);

        findViewById(R.id.btnLogout).setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });

        loadData();
    }

    private void loadData() {
        ApiService.get().getWeather().enqueue(new Callback<WeatherResponse>() {
            @Override
            public void onResponse(Call<WeatherResponse> call, Response<WeatherResponse> response) {
                if (response.isSuccessful() && response.body() != null) {
                    WeatherResponse body = response.body();
                    list.clear();
                    list.addAll(body.data);
                    adapter.notifyDataSetChanged();
                } else {
                    toast("Lỗi tải dữ liệu");
                }
            }

            @Override
            public void onFailure(Call<WeatherResponse> call, Throwable t) {
                toast("Lỗi kết nối: " + t.getMessage());
            }
        });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    public static class WeatherResponse {
        public boolean success;
        public List<Weather> data;
    }

    public static class Weather {
        @SerializedName("id_data")
        public String id;
        @SerializedName("temp_value")
        public String t;
        @SerializedName("humidity_value")
        public String h;
        @SerializedName("pressure_value")
        public String p;
        @SerializedName("wind_value")
        public String w;
        @SerializedName("created_at")
        public String d;
        @SerializedName("weather_name")
        public String name;
    }

    static class WeatherAdapter extends RecyclerView.Adapter<WeatherAdapter.H> {
        private List<Weather> list;

        WeatherAdapter(List<Weather> l) {
            this.list = l;
        }

        @NonNull
        @Override
        public H onCreateViewHolder(@NonNull ViewGroup p, int v) {
            return new H(LayoutInflater.from(p.getContext()).inflate(R.layout.item_weather, p, false));
        }

        @Override
        public void onBindViewHolder(@NonNull H h, int i) {
            Weather w = list.get(i);
            h.d.setText(w.d + (w.name != null ? " - " + w.name : ""));
            h.t.setText("Temp: " + w.t + "°C");
            h.h.setText("Humid: " + w.h + "%");
            h.p.setText("Pres: " + w.p + "");
            h.w.setText("Wind: " + w.w + "");
        }

        @Override
        public int getItemCount() {
            return list.size();
        }

        static class H extends RecyclerView.ViewHolder {
            TextView d, t, h, p, w;

            H(View v) {
                super(v);
                d = v.findViewById(R.id.tvDateTime);
                t = v.findViewById(R.id.tvTemp);
                h = v.findViewById(R.id.tvHumid);
                p = v.findViewById(R.id.tvPres);
                w = v.findViewById(R.id.tvWind);
            }
        }
    }
}
