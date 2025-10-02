package com.example.quiz2;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;

import java.util.Random;

public class MainActivity extends AppCompatActivity {
    private ImageView[] diceImages;
    private FrameLayout[] diceContainers;
    private TextView[] diceResults;
    private EditText totalResult;
    private int[] diceDrawables = {
            R.drawable.dice1, R.drawable.dice2, R.drawable.dice3,
            R.drawable.dice4, R.drawable.dice5, R.drawable.dice6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        diceImages = new ImageView[]{
                findViewById(R.id.diceImage),
                findViewById(R.id.diceImage2),
                findViewById(R.id.diceImage3),
                findViewById(R.id.diceImage4),
                findViewById(R.id.diceImage5)
        };
        diceContainers = new FrameLayout[]{
                findViewById(R.id.diceContainer1),
                findViewById(R.id.diceContainer2),
                findViewById(R.id.diceContainer3),
                findViewById(R.id.diceContainer4),
                findViewById(R.id.diceContainer5)
        };
        diceResults = new TextView[]{
                findViewById(R.id.diceResult),
                findViewById(R.id.diceResult2),
                findViewById(R.id.diceResult3),
                findViewById(R.id.diceResult4),
                findViewById(R.id.diceResult5)
        };
        totalResult = findViewById(R.id.totalResult);

        Spinner spinner = findViewById(R.id.spinner);
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.numbers_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
        showForSelection("1");
        spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selected = parent.getItemAtPosition(position).toString();
                showForSelection(selected);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });

        Button rollBtn = findViewById(R.id.rollButton);
        rollBtn.setOnClickListener(v -> rollVisibleDice());

        Spinner spinnerScreen = findViewById(R.id.spinnerScreen);
        ArrayAdapter<CharSequence> adapterScreen = ArrayAdapter.createFromResource(
                this, R.array.screen_array, android.R.layout.simple_spinner_item);
        adapterScreen.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerScreen.setAdapter(adapterScreen);
        spinnerScreen.setSelection(0);

        spinnerScreen.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String sel = parent.getItemAtPosition(position).toString();
                if ("BMI".equalsIgnoreCase(sel)) {
                    startActivity(new Intent(MainActivity.this, BMICalculator.class));
                    spinnerScreen.setSelection(0);
                }
            }
            @Override public void onNothingSelected(AdapterView<?> parent) { }
        });
    }

    private void showForSelection(String sel) {
        boolean[] visible = new boolean[]{false, false, false, false, false};
        switch (sel) {
            case "1": visible[0] = true; break;
            case "2": visible[1] = visible[2] = true; break;
            case "3": visible[0] = visible[1] = visible[2] = true; break;
            case "4": visible[1] = visible[2] = visible[3] = visible[4] = true; break;
            default: visible[0] = true;
        }
        for (int i = 0; i < 5; i++) {
            if (visible[i]) {
                diceContainers[i].setVisibility(View.VISIBLE);
                diceImages[i].setVisibility(View.VISIBLE);
                diceResults[i].setVisibility(View.VISIBLE);
            } else {
                diceContainers[i].setVisibility(View.GONE);
                diceImages[i].clearAnimation();
                diceImages[i].setVisibility(View.GONE);
                diceResults[i].setVisibility(View.GONE);
            }
        }
        resetDiceToDefault();
        totalResult.setText("");
    }

    private void resetDiceToDefault() {
        for (int i = 0; i < 5; i++) {
            diceImages[i].clearAnimation();
            diceImages[i].clearColorFilter();
            diceImages[i].setImageResource(R.drawable.dicegeneral);
            diceResults[i].setText("");
            diceContainers[i].setBackgroundColor(Color.TRANSPARENT);
        }
    }

    private void rollVisibleDice() {
        Random rand = new Random();
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            if (diceContainers[i].getVisibility() == View.VISIBLE) {
                int roll = rand.nextInt(6) + 1;
                diceResults[i].setText(String.valueOf(roll));
                diceImages[i].setImageResource(diceDrawables[roll - 1]);
                diceImages[i].startAnimation(AnimationUtils.loadAnimation(this, R.anim.rotate));
                int color = Color.rgb(rand.nextInt(256), rand.nextInt(256), rand.nextInt(256));
                //diceContainers[i].setBackgroundColor(color);
                diceImages[i].setColorFilter(color, PorterDuff.Mode.MULTIPLY);
                sum += roll;
            } else {
                diceImages[i].clearAnimation();
            }
        }
        totalResult.setText(String.valueOf(sum));
    }
}
