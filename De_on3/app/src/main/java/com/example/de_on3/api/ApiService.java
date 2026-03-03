package com.example.de_on3.api;

import com.example.de_on3.LoginActivity;
import com.example.de_on3.WeatherActivity;

import retrofit2.Call;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;

public interface ApiService {

   // Cập nhật đường dẫn cho khớp với thư mục thực tế (on thay vì ON)
   String BASE_URL = "http://10.0.2.2/on/De3/api/";

   @FormUrlEncoded
   @POST("login.php")
   Call<LoginActivity.LoginResponse> login(
           @Field("email") String email,
           @Field("password") String password
   );

   @GET("weather.php")
   Call<WeatherActivity.WeatherResponse> getWeather(

   );

   static ApiService get() {
       Retrofit retrofit = new Retrofit.Builder()
           .baseUrl(BASE_URL)
           .addConverterFactory(GsonConverterFactory.create())
           .build();
       return retrofit.create(ApiService.class);
   }
}
