package com.example.thewordlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class WordleActivity extends AppCompatActivity {

    public static final String FILE_NAME = "prefs_file";
    public static final String WORDLE_GAMES = "WORDLE_GAMES";
    public static final String DARK_MODE = "DARK_MODE";
    LinearLayout main;
    EditText guessInput;
    Button submitButton, mainMenuButton;
    TextView guessesRemainingText, nP, iP, iC, title;
    TextView[] row1, row2, row3, row4, row5;
    TextView[][] rows;
    WordleGame game;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_wordle);
        WordRepository.wordLists(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;

        });


        guessInput = findViewById(R.id.guess);
        submitButton = findViewById(R.id.submit);
        mainMenuButton = findViewById(R.id.mainMenu);
        guessesRemainingText = findViewById(R.id.guessesRemaining);
        nP = findViewById(R.id.notPres);
        iP = findViewById(R.id.isPres);
        iC = findViewById(R.id.isRight);
        title = findViewById(R.id.title);
        main = findViewById(R.id.main);
        row1 = new TextView[5];
        row2 = new TextView[5];
        row3 = new TextView[5];
        row4 = new TextView[5];
        row5 = new TextView[5];
        row1[0] = findViewById(R.id.first1);
        row1[1] = findViewById(R.id.first2);
        row1[2] = findViewById(R.id.first3);
        row1[3] = findViewById(R.id.first4);
        row1[4] = findViewById(R.id.first5);
        row2[0] = findViewById(R.id.second1);
        row2[1] = findViewById(R.id.second2);
        row2[2] = findViewById(R.id.second3);
        row2[3] = findViewById(R.id.second4);
        row2[4] = findViewById(R.id.second5);
        row3[0] = findViewById(R.id.third1);
        row3[1] = findViewById(R.id.third2);
        row3[2] = findViewById(R.id.third3);
        row3[3] = findViewById(R.id.third4);
        row3[4] = findViewById(R.id.third5);
        row4[0] = findViewById(R.id.fourth1);
        row4[1] = findViewById(R.id.fourth2);
        row4[2] = findViewById(R.id.fourth3);
        row4[3] = findViewById(R.id.fourth4);
        row4[4] = findViewById(R.id.fourth5);
        row5[0] = findViewById(R.id.fifth1);
        row5[1] = findViewById(R.id.fifth2);
        row5[2] = findViewById(R.id.fifth3);
        row5[3] = findViewById(R.id.fifth4);
        row5[4] = findViewById(R.id.fifth5);
        rows = new TextView[][]{row1, row2, row3, row4, row5};

        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        if(prefs.getBoolean(DARK_MODE, false)) {
            main.setBackgroundResource(R.color.black);
            guessesRemainingText.setTextColor(Color.WHITE);
            nP.setTextColor(Color.WHITE);
            iP.setTextColor(Color.WHITE);
            iC.setTextColor(Color.WHITE);
            title.setTextColor(Color.WHITE);
            guessInput.setTextColor(Color.WHITE);
        }
        game = new WordleGame();

        mainMenuButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mainActivity = new Intent(WordleActivity.this, MainActivity.class);
                startActivity(mainActivity);
                finish();
            }
        });

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int guessCount;
                String guess = guessInput.getText().toString().trim().toLowerCase();
                String error = game.validate(guess);
                int result[] = new int[game.WORD_LENGTH];

                if(error.equalsIgnoreCase("empty")){
                    Toast.makeText(WordleActivity.this, "Please enter a 5 letter word for your guess.", Toast.LENGTH_SHORT).show();
                    guessInput.setText("");
                } else if(error.equalsIgnoreCase("length")){
                    Toast.makeText(WordleActivity.this, "Please enter a 5 letter word for your guess.", Toast.LENGTH_SHORT).show();
                    guessInput.setText("");
                } else {
                    if(WordRepository.isValid(guess)) {
                        guessCount = game.getGuessCount();
                        result = game.submitGuess(guess);
                        for (int i = 0; i < game.WORD_LENGTH; i++) {
                            rows[guessCount][i].setText(String.valueOf(guess.charAt(i)));
                        }
                        final int row = guessCount;

                        for (int i = 0; i < game.WORD_LENGTH; i++) {
                            final View tile = rows[row][i];

                            //This block of code was generated by AI, I was not sure how to properly get this tile flipping animations working
                            final int backgroundColor;
                            if (result[i] == game.CORRECT) {
                                backgroundColor = R.drawable.cell_correct;
                            } else if (result[i] == game.PRESENT) {
                                backgroundColor = R.drawable.cell_present;
                            } else {
                                backgroundColor = R.drawable.cell_notpresent;
                            }

                            //This block of code was generated by AI, I was not sure how to properly get this tile flipping animations working
                            // keeps the 3D flip from looking stretched
                            tile.setCameraDistance(8000 * tile.getResources().getDisplayMetrics().density);

                            tile.animate()
                                    //setting flip durations so it is staggered
                                    .rotationX(90f)
                                    .setDuration(250)
                                    .setStartDelay(i * 300L)
                                    //Swap colour in middle of transition
                                    .withEndAction(() -> {
                                        tile.setBackgroundResource(backgroundColor);
                                        tile.animate()
                                                //flip back upright
                                                .rotationX(0f)
                                                .setDuration(250)
                                                .setStartDelay(0)
                                                .start();
                                    })
                                    .start();
                        }
                        //End of AI generated code

                        guessesRemainingText.setText("Guesses remaining: " + String.valueOf(game.getGuessesRemaining()));
                        guessInput.setText("");
                    } else {
                        Toast.makeText(WordleActivity.this, "Please enter a valid english word for your guess.", Toast.LENGTH_SHORT).show();
                    }
                    if(game.isOver()){
                        int games = prefs.getInt(WORDLE_GAMES, 0) + 1;
                        editor.putInt(WORDLE_GAMES, games).apply();
                        Intent resultActivity = new Intent(WordleActivity.this, ResultActivity.class);
                        resultActivity.putExtra("solved", game.isWon());
                        resultActivity.putExtra("guesses", game.getGuessCount());
                        resultActivity.putExtra("word", game.getSolution());
                        resultActivity.putExtra("game", 1);
                        startActivity(resultActivity);
                        finish();
                    }

                }

            }
        });
    }
}