package com.example.toolkit;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class CalculatorActivity extends AppCompatActivity {

    private EditText display;
    private StringBuilder input = new StringBuilder();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        display = findViewById(R.id.display);

        int[] numberButtons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
                R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7,
                R.id.btn8, R.id.btn9
        };

        int[] operatorButtons = {
                R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv
        };

        // Number button clicks
        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            input.append(b.getText());
            display.setText(input.toString());
        };

        for (int id : numberButtons) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        // Operator button clicks
        View.OnClickListener operatorClickListener = v -> {
            Button b = (Button) v;
            input.append(" ").append(b.getText()).append(" ");
            display.setText(input.toString());
        };

        for (int id : operatorButtons) {
            findViewById(id).setOnClickListener(operatorClickListener);
        }

        // Clear button
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            input.setLength(0);
            display.setText("");
        });

        // Equals button
        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            try {
                String expression = input.toString();
                double result = evaluate(expression);
                display.setText(String.valueOf(result));
                input.setLength(0);
                input.append(result);
            } catch (Exception e) {
                Toast.makeText(this, "Invalid Expression", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // Simple expression evaluator (supports +, -, *, /)
    private double evaluate(String expr) {
        expr = expr.replaceAll("\\s+", "");
        char[] arr = expr.toCharArray();
        double num = 0, lastNum = 0, result = 0;
        char op = '+';

        for (int i = 0; i < arr.length; i++) {
            char c = arr[i];
            if (Character.isDigit(c) || c == '.') {
                StringBuilder sb = new StringBuilder();
                while (i < arr.length && (Character.isDigit(arr[i]) || arr[i] == '.')) {
                    sb.append(arr[i++]);
                }
                i--;
                num = Double.parseDouble(sb.toString());

                switch (op) {
                    case '+': result += lastNum; lastNum = num; break;
                    case '-': result += lastNum; lastNum = -num; break;
                    case '*': lastNum = lastNum * num; break;
                    case '/': lastNum = lastNum / num; break;
                }
            } else {
                op = c;
            }
        }
        result += lastNum;
        return result;
    }
}
