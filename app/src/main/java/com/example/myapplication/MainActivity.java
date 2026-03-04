package com.example.myapplication;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerSource, spinnerDest;
    private EditText editValue;
    private TextView tvResult;


    String[] units = {
        "USD", "AUD", "EUR", "JPY", "GBP",
        "Miles per Gallon (mpg)", "Kilometers per Liter (km/L)",
        "Gallon (US)", "Liters",
        "Nautical Mile", "Kilometers",
        "Celsius", "Fahrenheit", "Kelvin"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        spinnerSource = findViewById(R.id.spinnerSource);
        spinnerDest = findViewById(R.id.spinnerDest);
        editValue = findViewById(R.id.editValue);
        Button btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);


        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, units);
        spinnerSource.setAdapter(adapter);
        spinnerDest.setAdapter(adapter);


        btnConvert.setOnClickListener(v -> {
            String source = spinnerSource.getSelectedItem().toString();
            String dest = spinnerDest.getSelectedItem().toString();
            String valStr = editValue.getText().toString();

            if (!valStr.isEmpty()) {
                double value = Double.parseDouble(valStr);
                double result = convertValue(source, dest, value);
                tvResult.setText(String.format("Result: %.2f", result));
            }
        });
    }


    private double convertValue(String source, String dest, double value) {

        if (source.equals("USD") && dest.equals("AUD")) return value * 1.55;
        if (source.equals("USD") && dest.equals("EUR")) return value * 0.92;
        if (source.equals("USD") && dest.equals("JPY")) return value * 148.50;
        if (source.equals("USD") && dest.equals("GBP")) return value * 0.78;


        if (source.equals("Miles per Gallon (mpg)") && dest.equals("Kilometers per Liter (km/L)")) return value * 0.425;
        if (source.equals("Gallon (US)") && dest.equals("Liters")) return value * 3.785;
        if (source.equals("Nautical Mile") && dest.equals("Kilometers")) return value * 1.852;


        if (source.equals("Celsius") && dest.equals("Fahrenheit")) return (value * 1.8) + 32;
        if (source.equals("Fahrenheit") && dest.equals("Celsius")) return (value - 32) / 1.8;
        if (source.equals("Celsius") && dest.equals("Kelvin")) return value + 273.15;


        return 0.0;
    }
}
