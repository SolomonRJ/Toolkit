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

public class ExpenseActivity extends AppCompatActivity {

    RecyclerView recycler;
    ExpenseAdapter adapter;
    List<String> items;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_expense);

        prefs = getSharedPreferences("toolkit_expense", MODE_PRIVATE);
        String saved = prefs.getString("expenses", "");
        if (saved.isEmpty()) items = new ArrayList<>();
        else items = new ArrayList<>(Arrays.asList(saved.split("\n")));

        recycler = findViewById(R.id.expense_recycler);
        adapter = new ExpenseAdapter(items);
        recycler.setLayoutManager(new LinearLayoutManager(this));
        recycler.setAdapter(adapter);

        FloatingActionButton fab = findViewById(R.id.expense_fab);
        fab.setOnClickListener(v -> showAddDialog());
    }

    void showAddDialog() {
        AlertDialog.Builder b = new AlertDialog.Builder(this);
        b.setTitle("Add Expense (desc:amount)");
        final EditText input = new EditText(this);
        input.setHint("e.g. Lunch:150");
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        b.setView(input);
        b.setPositiveButton("Add", (dialog, which) -> {
            String text = input.getText().toString().trim();
            if (!text.isEmpty()) {
                items.add(text);
                adapter.notifyItemInserted(items.size()-1);
                persist();
            }
        });
        b.setNegativeButton("Cancel", null);
        b.show();
    }

    void persist() {
        StringBuilder sb = new StringBuilder();
        for (String s : items) sb.append(s).append("\n");
        prefs.edit().putString("expenses", sb.toString()).apply();
    }
}
