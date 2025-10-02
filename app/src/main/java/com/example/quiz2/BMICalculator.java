package com.example.quiz2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Spinner;
import android.widget.ArrayAdapter;
import android.widget.AdapterView;

import java.text.DecimalFormat;

public class BMICalculator extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bmi);

        setupButtonListener();
        setupSpinner();
    }

    public void setupButtonListener() {
        Button button = findViewById(R.id.button);
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                EditText heightText = findViewById(R.id.heightInput);
                EditText weightText = findViewById(R.id.weightInput);
                EditText BMIResult = findViewById(R.id.BMIResult);
                TextView BMICategory = findViewById(R.id.BMICategory);

                String heightStr = heightText.getText().toString();
                String weightStr = weightText.getText().toString();

                if (heightStr.isEmpty() || weightStr.isEmpty()) {
                    BMIResult.setText("");
                    BMICategory.setText("Enter height and weight.");
                    return;
                }

                try {
                    double height = Double.parseDouble(heightStr);
                    double weight = Double.parseDouble(weightStr);
                    if (height <= 0 || weight <= 0) {
                        BMIResult.setText("");
                        BMICategory.setText("Height and weight must be > 0");
                        return;
                    }

                    double BMI = weight / (height * height);
                    DecimalFormat df = new DecimalFormat("0.00");
                    String BMI_trimmed = df.format(BMI);
                    BMIResult.setText(BMI_trimmed);

                    String BMI_Cat;
                    if (BMI < 15) BMI_Cat = "Very severely underweight";
                    else if (BMI < 16) BMI_Cat = "Severely underweight";
                    else if (BMI < 18.5) BMI_Cat = "Underweight";
                    else if (BMI < 25) BMI_Cat = "Normal";
                    else if (BMI < 30) BMI_Cat = "Overweight";
                    else if (BMI < 35) BMI_Cat = "Obese Class 1";
                    else if (BMI < 40) BMI_Cat = "Obese Class 2";
                    else BMI_Cat = "Obese Class 3";

                    BMICategory.setText(BMI_Cat);
                } catch (NumberFormatException e) {
                    BMIResult.setText("");
                    BMICategory.setText("Invalid input");
                }
            }
        });
    }

    public void setupSpinner() {
        Spinner spinnerScreen = findViewById(R.id.spinnerScreen);
        ArrayAdapter<CharSequence> adapterScreen = ArrayAdapter.createFromResource(
                this, R.array.screen_array, android.R.layout.simple_spinner_item);
        adapterScreen.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerScreen.setAdapter(adapterScreen);
        spinnerScreen.setSelection(1); // BMI

        spinnerScreen.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String sel = parent.getItemAtPosition(position).toString();
                if ("DiceRoller".equalsIgnoreCase(sel)) {
                    startActivity(new Intent(BMICalculator.this, MainActivity.class));
                    spinnerScreen.setSelection(1); // stay on BMI after return
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });
    }
}
