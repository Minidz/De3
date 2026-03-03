package com.example.de_on3;

import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.de_on3.api.ApiService;
import com.google.gson.annotations.SerializedName;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class LoginActivity extends AppCompatActivity {

    private EditText user, pass;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        user = findViewById(R.id.etUsername);
        pass = findViewById(R.id.etPassword);

        findViewById(R.id.btnLogin).setOnClickListener(v -> login());
    }

    private void login() {
        String u = user.getText().toString().trim();
        String p = pass.getText().toString().trim();

        if (u.isEmpty() || p.isEmpty()) {
            toast("Nhập đầy đủ thông tin");
            return;
        }

        ApiService.get().login(u, p).enqueue(new Callback<LoginResponse>() {
            @Override
            public void onResponse(Call<LoginResponse> call, Response<LoginResponse> res) {
                LoginResponse body = res.body();
                if (res.isSuccessful() && body != null && body.success) {
                    Intent i = new Intent(LoginActivity.this, WeatherActivity.class);
                    i.putExtra("USER_ID", body.userId);
                    startActivity(i);
                    finish();
                } else toast("Sai tài khoản hoặc mật khẩu");
            }

            @Override
            public void onFailure(Call<LoginResponse> call, Throwable t) {
                toast("Lỗi kết nối");
            }
        });
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }

    public static class LoginResponse {
        public boolean success;
        @SerializedName("user_id")
        public String userId;
    }
}