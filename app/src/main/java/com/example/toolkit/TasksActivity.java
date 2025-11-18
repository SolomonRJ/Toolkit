package com.example.toolkit;

import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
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

public class TasksActivity extends AppCompatActivity {

    RecyclerView recycler;
    TasksAdapter adapter;
    List<String> tasks;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tasks);

        prefs = getSharedPreferences("toolkit_tasks", MODE_PRIVATE);
        String saved = prefs.getString("tasks_list", "");
        if (saved.isEmpty()) tasks = new ArrayList<>();
        else tasks = new ArrayList<>(Arrays.asList(saved.split("\n")));

        recycler = findViewById(R.id.tasks_recycler);
        adapter = new TasksAdapter(tasks);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.tasks_fab);
        fab.setOnClickListener(v -> showAddDialog());
    }

    void showAddDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Add Task");
        final EditText input = new EditText(this);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        b.setView(input);
        b.setPositiveButton("Add", (dialog, which) -> {
            String text = input.getText().toString().trim();
            if (!text.isEmpty()) {
                tasks.add(text);
                adapter.notifyItemInserted(tasks.size()-1);
                persist();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    void persist() {
        StringBuilder sb = new StringBuilder();
        for (String s : tasks) {
            sb.append(s).append("\n");
        }
        prefs.edit().putString("tasks_list", sb.toString()).apply();
    }
}
