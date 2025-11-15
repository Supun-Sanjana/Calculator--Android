package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private TextView tvResult;
    private String currentNumber = "";
    private String operator = "";
    private double firstNumber = 0;
    private boolean isNewOperation = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvResult = findViewById(R.id.tvResult);

        // Number buttons
        int[] numberButtonIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener numberClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Button button = (Button) v;
                if (isNewOperation) {
                    currentNumber = "";
                    isNewOperation = false;
                }
                currentNumber += button.getText().toString();
                tvResult.setText(currentNumber);
            }
        };

        for (int id : numberButtonIds) {
            findViewById(id).setOnClickListener(numberClickListener);
        }

        // Operator buttons
        findViewById(R.id.btnAdd).setOnClickListener(v -> setOperator("+"));
        findViewById(R.id.btnSubtract).setOnClickListener(v -> setOperator("-"));
        findViewById(R.id.btnMultiply).setOnClickListener(v -> setOperator("×"));
        findViewById(R.id.btnDivide).setOnClickListener(v -> setOperator("÷"));

        // Decimal point
        findViewById(R.id.btnDot).setOnClickListener(v -> {
            if (isNewOperation) {
                currentNumber = "0";
                isNewOperation = false;
            }
            if (!currentNumber.contains(".")) {
                currentNumber += ".";
                tvResult.setText(currentNumber);
            }
        });

        // Clear button
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            currentNumber = "";
            operator = "";
            firstNumber = 0;
            isNewOperation = true;
            tvResult.setText("0");
        });

        // Delete button
        findViewById(R.id.btnDelete).setOnClickListener(v -> {
            if (!currentNumber.isEmpty() && !isNewOperation) {
                currentNumber = currentNumber.substring(0, currentNumber.length() - 1);
                tvResult.setText(currentNumber.isEmpty() ? "0" : currentNumber);
            }
        });

        // Plus/Minus button
        findViewById(R.id.btnPlusMinus).setOnClickListener(v -> {
            if (!currentNumber.isEmpty() && !currentNumber.equals("0")) {
                if (currentNumber.startsWith("-")) {
                    currentNumber = currentNumber.substring(1);
                } else {
                    currentNumber = "-" + currentNumber;
                }
                tvResult.setText(currentNumber);
            }
        });

        // Percent button
        findViewById(R.id.btnPercent).setOnClickListener(v -> {
            if (!currentNumber.isEmpty()) {
                double value = Double.parseDouble(currentNumber);
                value = value / 100;
                currentNumber = formatResult(value);
                tvResult.setText(currentNumber);
                isNewOperation = true;
            }
        });

        // Equals button
        findViewById(R.id.btnEquals).setOnClickListener(v -> calculateResult());
    }

    private void setOperator(String op) {
        if (!currentNumber.isEmpty()) {
            if (!operator.isEmpty()) {
                calculateResult();
            } else {
                firstNumber = Double.parseDouble(currentNumber);
            }
            operator = op;
            isNewOperation = true;
        }
    }

    private void calculateResult() {
        if (!operator.isEmpty() && !currentNumber.isEmpty()) {
            double secondNumber = Double.parseDouble(currentNumber);
            double result = 0;

            switch (operator) {
                case "+":
                    result = firstNumber + secondNumber;
                    break;
                case "-":
                    result = firstNumber - secondNumber;
                    break;
                case "×":
                    result = firstNumber * secondNumber;
                    break;
                case "÷":
                    if (secondNumber != 0) {
                        result = firstNumber / secondNumber;
                    } else {
                        tvResult.setText("Error");
                        currentNumber = "";
                        operator = "";
                        isNewOperation = true;
                        return;
                    }
                    break;
            }

            currentNumber = formatResult(result);
            tvResult.setText(currentNumber);
            firstNumber = result;
            operator = "";
            isNewOperation = true;
        }
    }

    private String formatResult(double result) {
        if (result == (long) result) {
            return String.valueOf((long) result);
        } else {
            return String.valueOf(result);
        }
    }
}