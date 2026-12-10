package com.example.thewordlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView welcome, tv2;
    Button wordle, hangman, wordSearch, preference, highscore;
    LinearLayout main;
    public static final String FILE_NAME = "prefs_file";
    public static final String DARK_MODE = "DARK_MODE";


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        welcome = findViewById(R.id.welcomeBack);
        tv2 = findViewById(R.id.tvChoose);
        wordle = findViewById(R.id.wordle);
        hangman = findViewById(R.id.hangman);
        wordSearch = findViewById(R.id.wordSearch);
        preference = findViewById(R.id.prefs);
        highscore = findViewById(R.id.personalBest);
        main = findViewById(R.id.main);


        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();
        if(prefs.contains("displayName") && !prefs.getBoolean("firstTimeFlag", true)){
            welcome.setText(getString(R.string.welcomeBack) + " " + prefs.getString("displayName",""));
        } else {
            welcome.setText(getString(R.string.welcomeNew) + " " + prefs.getString("displayName",""));
            editor.putBoolean("firstTimeFlag", false).apply();
        }

        if(prefs.getBoolean(DARK_MODE, false)){
            main.setBackgroundResource(R.color.black);
            welcome.setTextColor(Color.WHITE);
            tv2.setTextColor(Color.WHITE);
        }

        wordle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, WordleActivity.class);
                startActivity(i);
                finish();
            }
        });

        hangman.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, HangmanActivity.class);
                startActivity(i);
                finish();
            }
        });

        wordSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(MainActivity.this, SearchActivity.class);
                startActivity(i);
                finish();
            }
        });

        highscore.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, HighscoreActivity.class);
                startActivity(i);
                finish();
            }
        });

        preference.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(MainActivity.this, PreferenceActivity.class);
                startActivity(i);
                finish();
            }
        });
    }
}