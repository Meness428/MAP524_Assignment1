package com.meness.map524_assignment1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtDisplay, txtHistory;
    Button btnToggleMode;
    Calculator calculator = new Calculator();

    boolean isAdvancedMode = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        txtDisplay = findViewById(R.id.txtDisplay);
        txtHistory = findViewById(R.id.txtHistory);
        btnToggleMode = findViewById(R.id.btnToggleMode);

        // Digit Buttons
        int[] digitIds = {
                R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4,
                R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9
        };

        View.OnClickListener digitListener = v -> {
            Button b = (Button) v;
            String value = b.getText().toString();

            calculator.push(value);     // store digits
            txtDisplay.append(value);   // show on screen
        };

        for (int id : digitIds) {
            findViewById(id).setOnClickListener(digitListener);
        }

        // Operator Buttons
        int[] opIds = {
                R.id.btnPlus, R.id.btnMinus, R.id.btnMul, R.id.btnDiv
        };

        View.OnClickListener opListener = v -> {
            Button b = (Button) v;
            String op = b.getText().toString();

            calculator.push(op);                // store operator
            txtDisplay.append(" " + op + " ");  // show on screen
        };

        for (int id : opIds) {
            findViewById(id).setOnClickListener(opListener);
        }

        // Equal Button
        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            String fullExpression = txtDisplay.getText().toString();
            int result = calculator.calculate();            // compute left-to-right
            txtDisplay.setText(String.valueOf(result));

            // Add to history if in advanced mode
            if (isAdvancedMode) {
                txtHistory.append(fullExpression + " = " + result + "\n");
            }

            calculator.clear();                             // reset for next input
            calculator.push(String.valueOf(result));        // allow chaining
        });

        // Clear Button
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            calculator.clear();
            txtDisplay.setText("");
        });

        // Toggle Mode Button
        btnToggleMode.setOnClickListener(v -> {
            if(!isAdvancedMode) {
                // Switch to advanced mode
                isAdvancedMode = true;
                btnToggleMode.setText("Standard No History");
                txtHistory.setVisibility(View.VISIBLE);
            } else {
                // Switch to standard mode
                isAdvancedMode = false;
                btnToggleMode.setText("Advance with History");
                txtHistory.setVisibility(View.GONE);
            }
        });
    }
}