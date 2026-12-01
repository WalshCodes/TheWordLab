package com.example.thewordlab;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class HangmanActivity extends AppCompatActivity {
TextView lGuessed;
EditText guess;
ImageView hangmanIV;
Button submit, mainMenu;
TextView[] word;
private static final String testWord = "TEMPLE";
private String solution = "";
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_hangman);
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
        lGuessed = findViewById(R.id.lettersGuessed);
        guess = findViewById(R.id.guess);
        hangmanIV = findViewById(R.id.hangmanIV);
        submit = findViewById(R.id.submit);
        mainMenu = findViewById(R.id.mainMenu);
        //Preset word for testing
        solution = testWord.toLowerCase();

        //for (int i =0; i < solution.length(); i++){
        //    word[i].setText(solution.charAt(i));
        //}
        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

    }
}