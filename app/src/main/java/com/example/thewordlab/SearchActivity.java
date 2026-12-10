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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class SearchActivity extends AppCompatActivity {
    private boolean[] found;
    private int guesses = 0;
    private int foundWords = 0;
    public static final String FILE_NAME = "prefs_file";
    public static final String DARK_MODE = "DARK_MODE";
    LinearLayout main;
    TextView guessCount, title;
    TextView[] r1, r2, r3, r4, r5, r6, letterViews;
    TextView[][] rows;
    EditText input;
    Button submit, menu;

    private static class Puzzle {
        char[] letters;
        String[] words;

        Puzzle(String letters, String... words) {
            this.letters = letters.toCharArray();
            this.words = words;
        }
    }

    private static final Puzzle[] PUZZLES = {
            new Puzzle("STARE", "STARE", "SEAT", "TEAR", "ART", "EAT", "SAT"),
            new Puzzle("PLANE", "PLANE", "LEAN", "PLAN", "PEA", "PAN", "ALE"),
            new Puzzle("BRAIN", "BRAIN", "RAIN", "BARN", "BAR", "AIR", "RIB"),
            new Puzzle("PLANT", "PLANT", "PLAN", "PANT", "ANT", "TAP", "PAL"),
            new Puzzle("HOUSE", "HOUSE", "HOSE", "SHOE", "HUE", "USE", "SUE"),
            new Puzzle("CRANE", "CRANE", "CARE", "NEAR", "ARC", "CAN", "ERA"),
            new Puzzle("MOUSE", "MOUSE", "SOME", "MUSE", "SUM", "USE", "EMU"),
            new Puzzle("BREAD", "BREAD", "BEAD", "DEAR", "BAD", "RED", "ARE"),
            new Puzzle("CHAIR", "CHAIR", "HAIR", "CHAR", "AIR", "ARC", "CAR"),
            new Puzzle("SMILE", "SMILE", "SLIM", "LIME", "ELM", "LIE", "ISM"),
            new Puzzle("GRAPE", "GRAPE", "PEAR", "GAPE", "APE", "RAG", "PEG"),
            new Puzzle("STONE", "STONE", "NOTE", "TONS", "SON", "TOE", "NET"),
            new Puzzle("WORLD", "WORLD", "WORD", "LORD", "OWL", "ROW", "OLD"),
            new Puzzle("FLAME", "FLAME", "FAME", "MALE", "ELF", "ALE", "ELM"),
            new Puzzle("DREAM", "DREAM", "DARE", "MADE", "ARM", "RED", "MAD"),
            new Puzzle("CLOUD", "CLOUD", "COLD", "LOUD", "OLD", "COD", "DUO")
    };

    private char[] letters;
    private String[] words;

    @Override
    protected void onCreate(Bundle savedInstanceState){
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.search), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        input = findViewById(R.id.guess);
        submit = findViewById(R.id.submit);
        menu = findViewById(R.id.mainMenu);
        guessCount = findViewById(R.id.guessCount);
        title = findViewById(R.id.query);
        main = findViewById(R.id.search);

        r1 = new TextView[5];
        r2 = new TextView[4];
        r3 = new TextView[4];
        r4 = new TextView[3];
        r5 = new TextView[3];
        r6 = new TextView[3];
        r1[0] = findViewById(R.id.one1);
        r1[1] = findViewById(R.id.one2);
        r1[2] = findViewById(R.id.one3);
        r1[3] = findViewById(R.id.one4);
        r1[4] = findViewById(R.id.one5);
        r2[0] = findViewById(R.id.two1);
        r2[1] = findViewById(R.id.two2);
        r2[2] = findViewById(R.id.two3);
        r2[3] = findViewById(R.id.two4);
        r3[0] = findViewById(R.id.three1);
        r3[1] = findViewById(R.id.three2);
        r3[2] = findViewById(R.id.three3);
        r3[3] = findViewById(R.id.three4);
        r4[0] = findViewById(R.id.four1);
        r4[1] = findViewById(R.id.four2);
        r4[2] = findViewById(R.id.four3);
        r5[0] = findViewById(R.id.five1);
        r5[1] = findViewById(R.id.five2);
        r5[2] = findViewById(R.id.five3);
        r6[0] = findViewById(R.id.six1);
        r6[1] = findViewById(R.id.six2);
        r6[2] = findViewById(R.id.six3);
        rows = new TextView[][]{r1, r2, r3, r4, r5, r6};

        SharedPreferences prefs = getSharedPreferences(FILE_NAME, MODE_PRIVATE);

        setUpLetters();
        updateCount(); //Reset to 0

        if(prefs.getBoolean(DARK_MODE, false)) {
            main.setBackgroundResource(R.color.black);
            input.setTextColor(Color.WHITE);
            guessCount.setTextColor(Color.WHITE);
            title.setTextColor(Color.WHITE);
            letterViews[0].setTextColor(Color.WHITE);
            letterViews[1].setTextColor(Color.WHITE);
            letterViews[2].setTextColor(Color.WHITE);
            letterViews[3].setTextColor(Color.WHITE);
            letterViews[4].setTextColor(Color.WHITE);
        }

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                submitGuess();
            }
        });

        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent mainActivity = new Intent(SearchActivity.this, MainActivity.class);
                startActivity(mainActivity);
                finish();
            }
        });

    }

    private void setUpLetters() {
        Puzzle puzzle = PUZZLES[new Random().nextInt(PUZZLES.length)];
        letters = puzzle.letters;
        words = puzzle.words;
        found = new boolean[words.length];

        letterViews = new TextView[]{
                findViewById(R.id.letter1), findViewById(R.id.letter2),
                findViewById(R.id.letter3), findViewById(R.id.letter4),
                findViewById(R.id.letter5)
        };

        //Sorts the letters randomly
        List<Character> shuffled = new ArrayList<>();
        for (char c : letters) shuffled.add(c);
        Collections.shuffle(shuffled);

        //Makes the letters clickable
        for (int i = 0; i < letterViews.length; i++) {
            final String letter = String.valueOf(shuffled.get(i));
            letterViews[i].setText(letter);
            letterViews[i].setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (input.getText().length() < 5) {
                        input.append(letter);
                    }
                }
            });
        }
    }

    private void submitGuess(){
        String guess = input.getText().toString().trim().toUpperCase();

        if (guess.length() < 3){
            Toast.makeText(this, "Words are 3 to 5 letters long!", Toast.LENGTH_SHORT).show();
            return;
        }

        if(hasInvalidInput(guess)){
            Toast.makeText(this, "Use only the provided letters.", Toast.LENGTH_SHORT).show();
            return;
        }

        //Check if word has already been revealed
        for (int i = 0; i < words.length; i++) {
            if (found[i] && words[i].equals(guess)) {
                Toast.makeText(this, "You already found " + guess, Toast.LENGTH_SHORT).show();
                input.setText("");
                return;
            }
        }

        //Once guess is considered valid
        guesses++;
        updateCount();

        for (int i = 0; i < words.length; i++) {
            if (words[i].equals(guess)) {
                found[i] = true;
                foundWords++;
                revealWord(i);
                if (foundWords == words.length) {
                    //Update game count
                    SharedPreferences prefs = getSharedPreferences(HighscoreActivity.FILE_NAME, MODE_PRIVATE);
                    int games = prefs.getInt(HighscoreActivity.WSEARCH_GAMES, 0) + 1;
                    prefs.edit().putInt(HighscoreActivity.WSEARCH_GAMES, games).apply();

                    Intent result = new Intent(SearchActivity.this, ResultActivity.class);
                    result.putExtra("solved", true);
                    result.putExtra("guesses", guesses);
                    result.putExtra("word", words[0]);
                    result.putExtra("game", 3);
                    startActivity(result);
                    finish();
                    return;
                }
                input.setText("");
                return;
            }
        }
        Toast.makeText(this, "Not one of the hidden words.", Toast.LENGTH_SHORT).show();
        input.setText("");

    }

    private boolean hasInvalidInput(String guess){
        String valid = new String(letters);
        for (int i = 0; i < guess.length(); i++) {
            int index = valid.indexOf(guess.charAt(i));
            if (index == -1) {
                return true;
            }
            valid = valid.substring(0, index) + valid.substring(index + 1);
        }
        return false;
    }
    private void updateCount(){
        guessCount.setText("Guess Count: " + guesses);
    }

    private void revealWord(int rowIndex) {
        TextView[] row = rows[rowIndex];
        String word = words[rowIndex];
        for (int i = 0; i < row.length; i++) {
            row[i].setText(String.valueOf(word.charAt(i)));
        }
    }
}