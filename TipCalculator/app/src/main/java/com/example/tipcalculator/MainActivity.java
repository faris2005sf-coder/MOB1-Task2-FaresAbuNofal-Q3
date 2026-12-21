package com.example.tipcalculator;
import android.app.Activity;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Switch;

import java.util.Locale;

public class MainActivity extends Activity {

    private EditText billAmount;
    private EditText tipPercentage;
    private TextView tipResult;
    private Switch roundUpSwitch;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.billAmount);
        tipPercentage = findViewById(R.id.tipPercentage);
        tipResult = findViewById(R.id.tipResult);
        roundUpSwitch = findViewById(R.id.roundUpSwitch);

        TextWatcher watcher = new TextWatcher() {

            @Override
            public void beforeTextChanged(
                    CharSequence s, int start, int count, int after) {
            }

            @Override
            public void onTextChanged(
                    CharSequence s, int start, int before, int count) {
                calculateTip();
            }

            @Override
            public void afterTextChanged(Editable s) {
            }
        };

        billAmount.addTextChangedListener(watcher);
        tipPercentage.addTextChangedListener(watcher);

        roundUpSwitch.setOnCheckedChangeListener(
                (buttonView, isChecked) -> calculateTip()
        );

        calculateTip();
    }
    private void calculateTip() {

        String billText = billAmount.getText().toString().trim();
        String percentageText = tipPercentage.getText().toString().trim();

        if (billText.isEmpty() || percentageText.isEmpty()) {
            tipResult.setText("0.00");
            return;
        }

        try {

            double bill = Double.parseDouble(billText);
            double percentage = Double.parseDouble(percentageText);

            if (bill < 0 || percentage < 0) {
                tipResult.setText("0.00");
                return;
            }

            double tip = bill * percentage / 100;

            if (roundUpSwitch.isChecked()) {
                tip = Math.ceil(tip);
            }

            tipResult.setText(
                    String.format(Locale.getDefault(), "%.2f", tip)
            );

        } catch (NumberFormatException e) {
            tipResult.setText("0.00");
        }
    }
}