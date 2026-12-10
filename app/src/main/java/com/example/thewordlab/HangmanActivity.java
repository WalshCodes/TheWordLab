package com.example.thewordlab;

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class HangmanActivity extends AppCompatActivity {
TextView lGuessed, title;
LinearLayout main;
EditText guessInput;
ImageView hangmanIV;
Button submit, mainMenu;
TextView[] word;
String[] letters, guessed;
boolean inWord, win;
int guessCount, lives;
private static final String testWord = "TEMPLE";
public static final String FILE_NAME = "prefs_file";
public static final String DARK_MODE = "DARK_MODE";
private String solution = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_hangman);
        HangmanRepository.wordLists(this);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        word = new TextView[6];
        word[0] = findViewById(R.id.letter1);
        word[1] = findViewById(R.id.letter2);
        word[2] = findViewById(R.id.letter3);
        word[3] = findViewById(R.id.letter4);
        word[4] = findViewById(R.id.letter5);
        word[5] = findViewById(R.id.letter6);

        letters = new String[6];
        guessed = new String[26];

        lives = 6;
        guessCount = 0;

        lGuessed = findViewById(R.id.lettersGuessed);
        title = findViewById(R.id.title);
        guessInput = findViewById(R.id.guess);
        hangmanIV = findViewById(R.id.hangmanIV);
        submit = findViewById(R.id.submit);
        mainMenu = findViewById(R.id.mainMenu);
        main = findViewById(R.id.main);
        //Preset word for testing
        //solution = testWord.toLowerCase();
        solution = HangmanRepository.randomAnswer();

        for (int i =0; i < solution.length(); i++){
            letters[i] = String.valueOf(solution.charAt(i));
            word[i].setText("_");
        }
        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);

        if(prefs.getBoolean(DARK_MODE, false)) {
            main.setBackgroundResource(R.color.black);
            lGuessed.setTextColor(Color.WHITE);
            title.setTextColor(Color.WHITE);
            word[0].setTextColor(Color.WHITE);
            word[1].setTextColor(Color.WHITE);
            word[2].setTextColor(Color.WHITE);
            word[3].setTextColor(Color.WHITE);
            word[4].setTextColor(Color.WHITE);
            word[5].setTextColor(Color.WHITE);
            guessInput.setTextColor(Color.WHITE);
        }

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String guess = guessInput.getText().toString().toLowerCase();
                if(validate(guess)==1){
                    Toast.makeText(HangmanActivity.this, "Please enter a letter", Toast.LENGTH_SHORT).show();
                    guessInput.setText("");
                } else if(validate(guess)==2){
                    Toast.makeText(HangmanActivity.this, "You've already guessed that letter", Toast.LENGTH_SHORT).show();
                    guessInput.setText("");
                } else {
                    guessed[guessCount] = guess;
                    guessCount++;
                    inWord = false;
                    win = false;
                    for (int i =0; i < solution.length(); i++){
                        if(letters[i].equalsIgnoreCase(guess)){
                            word[i].setText(guess.toUpperCase());
                            inWord = true;
                            win = true;
                            for (int x =0; x < solution.length(); x++){
                                if (word[x].getText().toString().equals("_")){
                                    win = false;
                                }
                            }
                            if (win) {
                                Intent resultActivity = new Intent(HangmanActivity.this, ResultActivity.class);
                                resultActivity.putExtra("solved", win);
                                resultActivity.putExtra("guesses", guessCount);
                                resultActivity.putExtra("word", solution);
                                resultActivity.putExtra("game", 2);
                                startActivity(resultActivity);
                                finish();
                            }
                        }
                    }
                    if(!inWord){
                        lives--;
                        if(lives==5){
                            hangmanIV.setImageResource(R.drawable.hangman2);
                        } else if(lives==4){
                            hangmanIV.setImageResource(R.drawable.hangman3);
                        } else if(lives==3){
                            hangmanIV.setImageResource(R.drawable.hangman4);
                        } else if(lives==2){
                            hangmanIV.setImageResource(R.drawable.hangman5);
                        } else if(lives==1){
                            hangmanIV.setImageResource(R.drawable.hangman6);
                        } else if(lives==0){
                            hangmanIV.setImageResource(R.drawable.hangman7);
                            Intent resultActivity = new Intent(HangmanActivity.this, ResultActivity.class);
                            resultActivity.putExtra("solved", win);
                            resultActivity.putExtra("guesses", guessCount);
                            resultActivity.putExtra("word", solution);
                            resultActivity.putExtra("game", 2);
                            startActivity(resultActivity);
                            finish();
                        }
                    }
                    lGuessed.setText("");
                    String lguess = "";
                    for (int i = 0; i < guessed.length; i++){
                        if (!(guessed[i] == null)){
                            lGuessed.setText(lguess + guessed[i].toUpperCase() + " ");
                            lguess = lGuessed.getText().toString().toUpperCase();
                        }
                    }
                    guessInput.setText("");
                }
            }
        });

        mainMenu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(HangmanActivity.this, MainActivity.class);
                startActivity(i);
                finish();
            }
        });
    }
    public int validate(String guess){
        for (int i = 0; i < guessed.length; i++){
            if (guess.isEmpty()){
                return 1;
            } else if (!(guessed[i] == null)) {
                if (guessed[i].equalsIgnoreCase(guess)) {
                    return 2;
                }
            }
        }
        return 3;
    }
}