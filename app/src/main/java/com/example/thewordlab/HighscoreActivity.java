package com.example.thewordlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class HighscoreActivity extends AppCompatActivity {

    public static final String FILE_NAME = "prefs_file";
    public static final String WORDLE_HIGHSCORE = "WORDLE_HIGHSCORE";
    public static final String HANGMAN_HIGHSCORE = "HANGMAN_HIGHSCORE";
    public static final String WSEARCH_HIGHSCORE = "WSEARCH_HIGHSCORE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_highscore);

        Button wordleReset = findViewById(R.id.wordle_reset_button);
        Button hangmanReset = findViewById(R.id.hangman_reset_button);
        Button wSearchReset = findViewById(R.id.wsearch_reset_button);
        Button mainMenu = findViewById(R.id.main_menu_button);
        TextView wordleHscore = findViewById(R.id.wordle_highscore);
        TextView hangmanHscore = findViewById(R.id.hangman_highscore);
        TextView wSearchHscore = findViewById(R.id.wsearch_highscore);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        
        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        if (prefs.contains(WORDLE_HIGHSCORE)) {
            wordleHscore.setText(prefs.getInt(WORDLE_HIGHSCORE, 0) + " guesses");
        } else {
            wordleHscore.setText("No highscore set");
        }

        hangmanHscore.setText(String.valueOf(prefs.getInt(HANGMAN_HIGHSCORE, 0)));
        if (prefs.contains(HANGMAN_HIGHSCORE)) {
            wordleHscore.setText(prefs.getInt(HANGMAN_HIGHSCORE, 0) + " guesses");
        } else {
            wordleHscore.setText("No highscore set");
        }

        wSearchHscore.setText(String.valueOf(prefs.getInt(WSEARCH_HIGHSCORE, 0)));

        wordleReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.remove(WORDLE_HIGHSCORE).apply();
                wordleHscore.setText("No highscore set");
            }
        });

        hangmanReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.putInt(HANGMAN_HIGHSCORE, 0);
                editor.apply();
                hangmanHscore.setText(String.valueOf(prefs.getInt(HANGMAN_HIGHSCORE, 0)));
            }
        });

        wSearchReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.putInt(WSEARCH_HIGHSCORE, 0);
                editor.apply();
                wSearchHscore.setText(String.valueOf(prefs.getInt(WSEARCH_HIGHSCORE, 0)));
            }
        });

        mainMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HighscoreActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
    }
}