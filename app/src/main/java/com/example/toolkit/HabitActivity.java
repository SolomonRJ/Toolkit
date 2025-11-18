package com.example.toolkit;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class HabitActivity extends AppCompatActivity {

    RecyclerView recycler;
    HabitAdapter adapter;
    List<String> habits;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_habit);

        prefs = getSharedPreferences("toolkit_habits", MODE_PRIVATE);
        String saved = prefs.getString("habits", "");
        if (saved.isEmpty()) habits = new ArrayList<>();
        else habits = new ArrayList<>(Arrays.asList(saved.split("\n")));

        recycler = findViewById(R.id.habit_recycler);
        adapter = new HabitAdapter(habits);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.habit_fab);
        fab.setOnClickListener(v -> showAddDialog());
    }

    void showAddDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("New Habit");
        final EditText input = new EditText(this);
        input.setHint("Habit name");
        b.setView(input);
        b.setPositiveButton("Add", (dialog, which) -> {
            String t = input.getText().toString().trim();
            if (!t.isEmpty()) {
                habits.add(t);
                adapter.notifyItemInserted(habits.size()-1);
                persist();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    void persist() {
        StringBuilder sb = new StringBuilder();
        for (String s : habits) sb.append(s).append("\n");
        prefs.edit().putString("habits", sb.toString()).apply();
    }
}
