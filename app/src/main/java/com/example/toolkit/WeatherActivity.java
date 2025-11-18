package com.example.toolkit;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class WeatherActivity extends AppCompatActivity {
    EditText cityInput;
    Button getBtn;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weather);
        cityInput = findViewById(R.id.city_input);
        getBtn = findViewById(R.id.weather_get);
        result = findViewById(R.id.weather_result);

        getBtn.setOnClickListener(v -> {
            String city = cityInput.getText().toString().trim();
            if (city.isEmpty()) {
                Toast.makeText(this, "Enter a city", Toast.LENGTH_SHORT).show();
                return;
            }
            // Mock weather generator
            Random r = new Random(city.hashCode() + System.currentTimeMillis());
            int temp = 15 + r.nextInt(15); // 15-29
            int humidity = 30 + r.nextInt(60);
            String desc = (r.nextBoolean() ? "Sunny" : "Cloudy");
            result.setText(String.format("%s\nTemperature: %d°C\nHumidity: %d%%\n%s", city, temp, humidity, desc));
        });
    }
}
