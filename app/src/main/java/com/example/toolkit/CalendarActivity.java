package com.example.toolkit;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.CalendarContract;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class CalendarActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calendar);

        TextView label = findViewById(R.id.calendar_label);
        Button open = findViewById(R.id.open_calendar);

        open.setOnClickListener(v -> {
            // try open native calendar
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse("content://com.android.calendar/time/"));
                startActivity(intent);
            } catch (Exception e) {
                Toast.makeText(this, "Unable to open calendar on this device", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
