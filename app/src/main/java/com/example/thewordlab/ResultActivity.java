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

public class ResultActivity extends AppCompatActivity {

    public static final String FILE_NAME = "prefs_file";
    public static final String WORDLE_HIGHSCORE = "WORDLE_HIGHSCORE";
    public static final String HANGMAN_HIGHSCORE = "HANGMAN_HIGHSCORE";
    public static final String SEARCH_HIGHSCORE = "SEARCH_HIGHSCORE";
    public static final String WORDLE_GAMES = "WORDLE_GAMES";
    public static final String HANGMAN_GAMES = "HANGMAN_GAMES";
    public static final String WSEARCH_GAMES = "WSEARCH_GAMES";
    public static final String DARK_MODE = "DARK_MODE";
    TextView solvedIt, revealWord, totalGuesses, personalBest, newPB;
    Button playAgain, mainMenu;
    LinearLayout main;
    boolean solved;
    int guesses, game;
    String word;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_result);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        solvedIt = findViewById(R.id.solvedIt);
        revealWord = findViewById(R.id.revealWord);
        totalGuesses = findViewById(R.id.totalGuesses);
        personalBest = findViewById(R.id.personalBest);
        newPB = findViewById(R.id.newPB);
        playAgain = findViewById(R.id.playAgain);
        mainMenu = findViewById(R.id.mainMenu);
        main = findViewById(R.id.main);

        Intent i = getIntent();
        solved = i.getBooleanExtra("solved", false);
        guesses = i.getIntExtra("guesses", 0);
        word = i.getStringExtra("word");
        game = i.getIntExtra("game", 0);


        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        if (game == 1) {
            int played = prefs.getInt(WORDLE_GAMES, 0);
            editor.putInt(WORDLE_GAMES, played + 1).apply();
        } else if (game == 2) {
            int played = prefs.getInt(WORDLE_GAMES, 0);
            editor.putInt(WORDLE_GAMES, played + 1).apply();
        } else if (game == 3) {
            int played = prefs.getInt(WORDLE_GAMES, 0);
            editor.putInt(WORDLE_GAMES, played + 1).apply();
        }
        
        if(prefs.getBoolean(DARK_MODE, false)){
            main.setBackgroundResource(R.color.black);
            solvedIt.setTextColor(Color.WHITE);
            revealWord.setTextColor(Color.WHITE);
            totalGuesses.setTextColor(Color.WHITE);
            personalBest.setTextColor(Color.WHITE);
            newPB.setTextColor(Color.WHITE);
        }

        if (game == 1) {
            boolean hasBest = prefs.contains(WORDLE_HIGHSCORE);
            int oldBest = prefs.getInt(WORDLE_HIGHSCORE, 5);
            boolean isNewPB = solved && guesses < oldBest;

            if (isNewPB) {
                prefs.edit().putInt(WORDLE_HIGHSCORE, guesses).apply();
                newPB.setText("New personal best!");
                newPB.setVisibility(View.VISIBLE);
            } else {
                newPB.setVisibility(View.GONE);
            }

            if (isNewPB || hasBest) {
                personalBest.setText("Personal best: " + (isNewPB ? guesses : oldBest) + " guesses");
            } else {
                personalBest.setText("Personal best: N/A");
            }
        } else if (game == 2) {
            boolean hasBest = prefs.contains(HANGMAN_HIGHSCORE);
            int oldBest = prefs.getInt(HANGMAN_HIGHSCORE, 20);
            boolean isNewPB = solved && guesses < oldBest;

            if (isNewPB) {
                prefs.edit().putInt(HANGMAN_HIGHSCORE, guesses).apply();
                newPB.setText("New personal best!");
                newPB.setVisibility(View.VISIBLE);
            } else {
                newPB.setVisibility(View.GONE);
            }

            if (isNewPB || hasBest) {
                personalBest.setText("Personal best: " + (isNewPB ? guesses : oldBest) + " guesses");
            } else {
                personalBest.setText("Personal best: N/A");
            }
        } else if (game == 3) {
            boolean hasBest = prefs.contains(SEARCH_HIGHSCORE);
            int oldBest = prefs.getInt(SEARCH_HIGHSCORE, 999);
            boolean isNewPB = solved && guesses < oldBest;

            if (isNewPB) {
                prefs.edit().putInt(SEARCH_HIGHSCORE, guesses).apply();
                newPB.setText("New personal best!");
                newPB.setVisibility(View.VISIBLE);
            } else {
                newPB.setVisibility(View.GONE);
            }

            if (isNewPB || hasBest) {
                personalBest.setText("Personal best: " + (isNewPB ? guesses : oldBest) + " guesses");
            } else {
                personalBest.setText("Personal best: N/A");
            }
        }

        if(solved){
            solvedIt.setText(R.string.result_solved);
        } else {
            solvedIt.setText(R.string.result_failed);
        }

        revealWord.setText(getString(R.string.result_word) + " " + word);
        totalGuesses.setText(getString(R.string.result_guesses) + " " + guesses);

        playAgain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(game == 1){
                    Intent wordle = new Intent(ResultActivity.this, WordleActivity.class);
                    startActivity(wordle);
                    finish();
                } else if (game == 2){
                    Intent hangman = new Intent(ResultActivity.this, HangmanActivity.class);
                    startActivity(hangman);
                    finish();
                } else if (game == 3){
                    Intent search = new Intent(ResultActivity.this, SearchActivity.class);
                    startActivity(search);
                    finish();
                }
            }
        });

        mainMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(ResultActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });


    }
}