package com.example.practica14;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;


public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    TextView tvResult;
    String firstNumStr = "";
    String operation = "";
    boolean isNewOp = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvResult = findViewById(R.id.tvResult);


        int[] buttons = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9,
                R.id.btnDot, R.id.btnAdd, R.id.btnSub, R.id.btnMult,
                R.id.btnDiv, R.id.btnEq, R.id.btnAC, R.id.btnDel, R.id.btnPercent
        };

        for (int id : buttons) {
            Button b = findViewById(id);
            if (b != null) b.setOnClickListener(this);
        }
    }

    @Override
    public void onClick(View v) {

        String textBtn = ((Button) v).getText().toString();
        int id = v.getId();


        if (id == R.id.btn0 || id == R.id.btn1 || id == R.id.btn2 || id == R.id.btn3 ||
                id == R.id.btn4 || id == R.id.btn5 || id == R.id.btn6 || id == R.id.btn7 ||
                id == R.id.btn8 || id == R.id.btn9 || id == R.id.btnDot) {

            if (isNewOp) {
                tvResult.setText("");
                isNewOp = false;
            }
            tvResult.append(textBtn);
        }


        else if (id == R.id.btnAdd || id == R.id.btnSub || id == R.id.btnMult || id == R.id.btnDiv) {
            firstNumStr = tvResult.getText().toString();
            operation = textBtn;
            isNewOp = true;
        }


        else if (id == R.id.btnEq) {
            String secondNumStr = tvResult.getText().toString();
            if (!firstNumStr.isEmpty() && !secondNumStr.isEmpty()) {
                calculate(firstNumStr, secondNumStr, operation);
                isNewOp = true;
            }
        }


        else if (id == R.id.btnAC) {
            tvResult.setText("0");
            firstNumStr = "";
            operation = "";
            isNewOp = true;
        }


        else if (id == R.id.btnDel) {
            String str = tvResult.getText().toString();
            if (!str.isEmpty()) {
                tvResult.setText(str.substring(0, str.length() - 1));
            }
        }
    }


    @SuppressLint({"SetTextI18n", "DefaultLocale"})
    private void calculate(String n1, String n2, String op) {
        float num1 = Float.parseFloat(n1);
        float num2 = Float.parseFloat(n2);
        float res = 0;

        switch (op) {
            case "+":
                res = num1 + num2;
                break;
            case "-":
                res = num1 - num2;
                break;
            case "*":
                res = num1 * num2;
                break;
            case "/":

                if (num2 == 0) {
                    tvResult.setText("Error");
                    return;
                }
                res = num1 / num2;
                break;
        }


        if (res == (long) res)
            tvResult.setText(String.format("%d", (long) res));
        else
            tvResult.setText(String.format("%s", res));
    }
}