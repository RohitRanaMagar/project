package com.gandaki.piratearhunt.utils;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;

public class WeatherAPI {
    private static final String API_KEY = "0d014c702841458cd7fe8fede4250d06";
    private static final String BASE_URL = "https://api.openweathermap.org/data/2.5/weather";
    
    private OkHttpClient client;

    public interface WeatherCallback {
        void onWeatherReceived(String weather, double temperature);
        void onError(String error);
    }

    public WeatherAPI() {
        client = new OkHttpClient();
    }

    public void getCurrentWeather(double lat, double lon, WeatherCallback callback) {
        String url = BASE_URL + "?lat=" + lat + "&lon=" + lon + "&appid=" + API_KEY + "&units=metric";
        
        Request request = new Request.Builder()
            .url(url)
            .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                callback.onError(e.getMessage());
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    try {
                        String responseBody = response.body().string();
                        JSONObject json = new JSONObject(responseBody);
                        
                        JSONObject weather = json.getJSONArray("weather").getJSONObject(0);
                        String weatherDescription = weather.getString("description");
                        
                        JSONObject main = json.getJSONObject("main");
                        double temperature = main.getDouble("temp");
                        
                        callback.onWeatherReceived(weatherDescription, temperature);
                        
                    } catch (JSONException e) {
                        callback.onError("Failed to parse weather data");
                    }
                } else {
                    callback.onError("Weather API request failed");
                }
            }
        });
    }
}