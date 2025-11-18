package com.example.toolkit;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements AppAdapter.OnItemClickListener {

    RecyclerView recyclerView;
    AppAdapter adapter;
    List<AppItem> items;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // Edge-to-edge helper from your original
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        recyclerView = findViewById(R.id.recycler);
        items = new ArrayList<>();
        items.add(new AppItem("Calendar", "Open system calendar", CalendarActivity.class));
        items.add(new AppItem("My Tasks", "Add & manage tasks", TasksActivity.class));
        items.add(new AppItem("Expense Tracker", "Track income & expense", ExpenseActivity.class));
        items.add(new AppItem("Weather", "Get mock weather", WeatherActivity.class));
        items.add(new AppItem("Notes", "Save quick notes", NotesActivity.class));
        items.add(new AppItem("Habit Tracker", "Track daily habits", HabitActivity.class));
        items.add(new AppItem("Quiz", "Take a quick quiz", QuizActivity.class));
        items.add(new AppItem("Calculator", "Simple calculator", CalculatorActivity.class));

        adapter = new AppAdapter(items, this);
        recyclerView.setLayoutManager(new GridLayoutManager(this, 2));
        recyclerView.setAdapter(adapter);
    }

    @Override
    public void onItemClick(int position) {
        AppItem it = items.get(position);
        Intent i = new Intent(this, it.activityClass);
        startActivity(i);
    }
}
