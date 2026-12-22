package com.katza.yehonatanleshemproject;

import android.os.Bundle;
import android.graphics.Color;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private int secretNumber;
    private int selectedNumber;
    private int attempts;
    private int defaultTextColor;

    private final int MAX_ATTEMPTS = 10;

    private TextView txtNumber;
    private TextView txtFeedback;
    private TextView txtAttempts;

    private Button btnPlus;
    private Button btnMinus;
    private Button btnPlus10;
    private Button btnMinus10;
    private Button btnCheck;
    private Button btnNewGame;

    private ImageView imgTrophy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtNumber = findViewById(R.id.txtNumber);
        txtFeedback = findViewById(R.id.txtFeedback);
        txtAttempts = findViewById(R.id.txtAttempts);

        btnPlus = findViewById(R.id.btnPlus);
        btnMinus = findViewById(R.id.btnMinus);
        btnPlus10 = findViewById(R.id.btnPlus10);
        btnMinus10 = findViewById(R.id.btnMinus10);
        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);

        imgTrophy = findViewById(R.id.imgTrophy);

        defaultTextColor = txtFeedback.getCurrentTextColor();

        btnPlus.setOnClickListener(v -> changeNumber(1));

        btnMinus.setOnClickListener(v -> changeNumber(-1));

        btnPlus10.setOnClickListener(v -> changeNumber(10));

        btnMinus10.setOnClickListener(v -> changeNumber(-10));

        btnCheck.setOnClickListener(v -> checkGuess());

        btnNewGame.setOnClickListener(v -> newGame());

        newGame();
    }

    // Change the selected number
    private void changeNumber(int amount) {

        selectedNumber = selectedNumber + amount;

        if (selectedNumber > 100) {
            selectedNumber = 100;
        }

        if (selectedNumber < 1) {
            selectedNumber = 1;
        }

        txtNumber.setText(String.valueOf(selectedNumber));
    }

    // Start a new game
    private void newGame() {

        Random random = new Random();

        secretNumber = random.nextInt(100) + 1;
        selectedNumber = 50;
        attempts = 0;

        txtNumber.setText(String.valueOf(selectedNumber));

        txtAttempts.setText("ניסיונות: 0 מתוך 10");

        txtFeedback.setText("נסו לנחש את המספר!");
        txtFeedback.setTextColor(defaultTextColor);

        imgTrophy.setVisibility(View.GONE);

        setGameButtonsEnabled(true);
    }

    // Check the user's guess
    private void checkGuess() {

        attempts++;

        txtAttempts.setText(
                "ניסיונות: " + attempts + " מתוך 10"
        );

        int distance = Math.abs(selectedNumber - secretNumber);

        // Correct guess
        if (selectedNumber == secretNumber) {

            txtFeedback.setText("כל הכבוד! הצלחת!");
            txtFeedback.setTextColor(Color.GREEN);

            imgTrophy.setVisibility(View.VISIBLE);

            setGameButtonsEnabled(false);
        }

        // No attempts remaining
        else if (attempts >= MAX_ATTEMPTS) {

            txtFeedback.setText(
                    "הפסדת! המספר היה " + secretNumber
            );

            txtFeedback.setTextColor(Color.RED);

            setGameButtonsEnabled(false);
        }

        // Incorrect guess
        else {

            String feedback;

            if (selectedNumber < secretNumber) {
                feedback = "המספר קטן מדי!";
            } else {
                feedback = "המספר גדול מדי!";
            }

            if (distance <= 5) {
                feedback += " רותח";
            } else if (distance <= 10) {
                feedback += " חם";
            } else if (distance <= 20) {
                feedback += " קר";
            } else {
                feedback += " קפוא";
            }

            txtFeedback.setText(feedback);
            txtFeedback.setTextColor(Color.RED);
        }
    }

    // Enable or disable the game buttons
    private void setGameButtonsEnabled(boolean enabled) {

        btnPlus.setEnabled(enabled);
        btnMinus.setEnabled(enabled);
        btnPlus10.setEnabled(enabled);
        btnMinus10.setEnabled(enabled);
        btnCheck.setEnabled(enabled);
    }
}