package com.example.currency_converter;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AppCompatDelegate;

public class MainActivity extends AppCompatActivity {
    EditText amount;
    Spinner from, to;
    TextView result;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        // Apply theme before super.onCreate
        SharedPreferences sharedPreferences = getSharedPreferences("ThemePrefs", MODE_PRIVATE);
        boolean isDarkMode = sharedPreferences.getBoolean("isDarkMode", false);
        if (isDarkMode) {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        } else {
            AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
        }

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        amount = findViewById(R.id.amount);
        from = findViewById(R.id.from);
        to = findViewById(R.id.to);
        result = findViewById(R.id.result);

        String[] currencies = {"INR", "USD", "EUR", "JPY"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, currencies);

        from.setAdapter(adapter);
        to.setAdapter(adapter);
    }

    public void convertCurrency(View view) {
        String input = amount.getText().toString();
        if (input.isEmpty()) {
            result.setText("Please enter an amount");
            return;
        }
        double amt = Double.parseDouble(input);

        String f = from.getSelectedItem().toString();
        String t = to.getSelectedItem().toString();

        double res = convert(f, t, amt);

        result.setText(String.format("Result: %.2f %s", res, t));
    }

    public void openSettings(View view) {
        Intent intent = new Intent(this, SettingsActivity.class);
        startActivity(intent);
    }

    double convert(String from, String to, double amount) {
        double inr = 0;

        // Conversion rates as of a certain point (simplified)
        switch (from) {
            case "USD": inr = amount * 83.0; break;
            case "EUR": inr = amount * 90.0; break;
            case "JPY": inr = amount * 0.55; break;
            case "INR": inr = amount; break;
        }

        switch (to) {
            case "USD": return inr / 83.0;
            case "EUR": return inr / 90.0;
            case "JPY": return inr / 0.55;
            case "INR": return inr;
        }
        return 0;
    }
}