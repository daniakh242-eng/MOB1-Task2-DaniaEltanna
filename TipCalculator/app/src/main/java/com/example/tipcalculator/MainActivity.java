
package com.example.tipcalculator;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import android.widget.Switch;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText billAmount;
    EditText tipPercentage;
    Switch roundUpSwitch;
    TextView tipResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        billAmount = findViewById(R.id.billAmount);
        tipPercentage = findViewById(R.id.tipPercentage);
        roundUpSwitch = findViewById(R.id.roundUpSwitch);
        tipResult = findViewById(R.id.tipResult);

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
                (buttonView, isChecked) -> calculateTip());

        calculateTip();
    }

    private void calculateTip() {

        String billText = billAmount.getText().toString();
        String percentageText = tipPercentage.getText().toString();

        if (billText.isEmpty() || percentageText.isEmpty()) {
            tipResult.setText("Tip Amount: $0.00");
            return;
        }

        double bill = Double.parseDouble(billText);
        double percentage = Double.parseDouble(percentageText);

        if (bill < 0 || percentage < 0) {
            tipResult.setText("Tip Amount: $0.00");
            return;
        }

        double tip = bill * percentage / 100;

        if (roundUpSwitch.isChecked()) {
            tip = Math.ceil(tip);
        }

        tipResult.setText(String.format(
                Locale.US, "Tip Amount: $%.2f", tip));
    }
}
