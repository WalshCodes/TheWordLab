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

public class HighscoreActivity extends AppCompatActivity {

    public static final String FILE_NAME = "prefs_file";
    public static final String WORDLE_HIGHSCORE = "WORDLE_HIGHSCORE";
    public static final String HANGMAN_HIGHSCORE = "HANGMAN_HIGHSCORE";
    public static final String WSEARCH_HIGHSCORE = "WSEARCH_HIGHSCORE";
    public static final String WORDLE_GAMES = "WORDLE_GAMES";
    public static final String HANGMAN_GAMES = "HANGMAN_GAMES";
    public static final String WSEARCH_GAMES = "WSEARCH_GAMES";
    public static final String DARK_MODE = "DARK_MODE";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_highscore);

        Button mainMenu = findViewById(R.id.main_menu_button);
        TextView title = findViewById(R.id.highscore_title);
        TextView wordleHscore = findViewById(R.id.wordle_highscore);
        TextView hangmanHscore = findViewById(R.id.hangman_highscore);
        TextView wSearchHscore = findViewById(R.id.wsearch_highscore);
        TextView wordleGames = findViewById(R.id.wordle_games);
        TextView hangmanGames = findViewById(R.id.hangman_games);
        TextView wordSGames = findViewById(R.id.wsearch_games);
        LinearLayout main = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        if(prefs.getBoolean(DARK_MODE, false)){
            main.setBackgroundResource(R.color.black);
            title.setTextColor(Color.WHITE);
            wordleHscore.setTextColor(Color.WHITE);
            hangmanHscore.setTextColor(Color.WHITE);
            wSearchHscore.setTextColor(Color.WHITE);
            wordleGames.setTextColor(Color.WHITE);
            hangmanGames.setTextColor(Color.WHITE);
            wordSGames.setTextColor(Color.WHITE);
        }

        String name = prefs.getString("displayName", "");
        if (name.isEmpty()) {
            title.setText(getString(R.string.best_results));
        } else {
            title.setText(name + "'s " + getString(R.string.best_results));
        }

        wordleHscore.setText(getString(R.string.wordle_label) + " " + scoreText(WORDLE_HIGHSCORE));
        hangmanHscore.setText(getString(R.string.hangman_label) + " " + scoreText(HANGMAN_HIGHSCORE));
        wSearchHscore.setText(getString(R.string.wsearch_label) + " " + scoreText(WSEARCH_HIGHSCORE));

        wordleGames.setText(getString(R.string.games_played) + " " + prefs.getInt(WORDLE_GAMES, 0));
        hangmanGames.setText(getString(R.string.games_played) + " " + prefs.getInt(HANGMAN_GAMES, 0));
        wordSGames.setText(getString(R.string.games_played) + " " + prefs.getInt(WSEARCH_GAMES, 0));

        mainMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HighscoreActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });

    }
    private String scoreText(String key) {
        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        if (prefs.contains(key) && prefs.getInt(key, 0) != 0) {
            return prefs.getInt(key, 0) + " " + getString(R.string.guesses_label);
        }
        return getString(R.string.no_score);
    }
}