package com.example.toolkit;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class QuizActivity extends AppCompatActivity {

    TextView qText;
    RadioGroup options;
    Button next;
    int index = 0;
    int score = 0;

    String[] questions = {
            "Which language is used for Android native apps?",
            "2 + 2 * 2 = ?",
            "Which component represents a single screen in Android?"
    };

    String[][] answers = {
            {"Java", "Python", "HTML"},
            {"6", "8", "4"},
            {"Activity", "Service", "BroadcastReceiver"}
    };

    int[] correct = {0,0,0}; // indices of correct answers

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        qText = findViewById(R.id.quiz_q);
        options = findViewById(R.id.quiz_options);
        next = findViewById(R.id.quiz_next);

        showQuestion();

        next.setOnClickListener(v -> {
            int selectedId = options.getCheckedRadioButtonId();
            if (selectedId == -1) {
                Toast.makeText(this, "Choose an answer", Toast.LENGTH_SHORT).show();
                return;
            }
            RadioButton rb = findViewById(selectedId);
            int choice = options.indexOfChild(rb);
            if (choice == correct[index]) score++;
            index++;
            if (index >= questions.length) {
                Toast.makeText(this, "Quiz finished. Score: " + score + "/" + questions.length, Toast.LENGTH_LONG).show();
                finish();
                return;
            }
            showQuestion();
        });
    }

    void showQuestion() {
        qText.setText(questions[index]);
        options.removeAllViews();
        for (int i = 0; i < answers[index].length; i++) {
            RadioButton rb = new RadioButton(this);
            rb.setText(answers[index][i]);
            options.addView(rb);
        }
    }
}
