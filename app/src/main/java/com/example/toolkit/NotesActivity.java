package com.example.toolkit;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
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

public class NotesActivity extends AppCompatActivity {

    RecyclerView recycler;
    NotesAdapter adapter;
    List<String> notes;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        prefs = getSharedPreferences("toolkit_notes", MODE_PRIVATE);
        String saved = prefs.getString("notes", "");
        if (saved.isEmpty()) notes = new ArrayList<>();
        else notes = new ArrayList<>(Arrays.asList(saved.split("\n---\n")));

        recycler = findViewById(R.id.notes_recycler);
        adapter = new NotesAdapter(notes);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.notes_fab);
        fab.setOnClickListener(v -> showAddDialog());
    }

    void showAddDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("New Note");
        final EditText input = new EditText(this);
        input.setHint("Write note...");
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        b.setView(input);
        b.setPositiveButton("Save", (dialog, which) -> {
            String text = input.getText().toString().trim();
            if (!text.isEmpty()) {
                notes.add(text);
                adapter.notifyItemInserted(notes.size()-1);
                persist();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    void persist() {
        StringBuilder sb = new StringBuilder();
        for (String s : notes) {
            sb.append(s).append("\n---\n");
        }
        prefs.edit().putString("notes", sb.toString()).apply();
    }
}
