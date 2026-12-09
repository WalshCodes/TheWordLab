package com.example.thewordlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class PreferenceActivity extends AppCompatActivity {
    public static final String FILE_NAME = "prefs_file";
    public static final String WORDLE_HIGHSCORE = "WORDLE_HIGHSCORE";
    public static final String HANGMAN_HIGHSCORE = "HANGMAN_HIGHSCORE";
    public static final String WSEARCH_HIGHSCORE = "WSEARCH_HIGHSCORE";

    Button lightButton, darkButton, wordleReset, hangmanReset, wSearchReset, mainMenu;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_preference);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lightButton = findViewById(R.id.light_button);
        darkButton = findViewById(R.id.dark_button);
        wordleReset = findViewById(R.id.wordle_reset_button);
        hangmanReset = findViewById(R.id.hangman_reset_button);
        wSearchReset = findViewById(R.id.wsearch_reset_button);
        mainMenu = findViewById(R.id.main_menu_button);
        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        wordleReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.remove(WORDLE_HIGHSCORE).apply();
                Toast.makeText(PreferenceActivity.this, "Wordle highscore reset", Toast.LENGTH_SHORT).show();
            }
        });

        hangmanReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.remove(HANGMAN_HIGHSCORE).apply();
                Toast.makeText(PreferenceActivity.this, "Hangman highscore reset", Toast.LENGTH_SHORT).show();
            }
        });

        wSearchReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                editor.remove(WSEARCH_HIGHSCORE).apply();
                Toast.makeText(PreferenceActivity.this, "Word Search highscore reset", Toast.LENGTH_SHORT).show();
            }
        });

        mainMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(PreferenceActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });

    }
}