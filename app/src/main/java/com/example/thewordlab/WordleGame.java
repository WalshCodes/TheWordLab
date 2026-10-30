package com.example.thewordlab;

import java.util.Random;

public class WordleGame {

    private static final String[] WORDS = {
            "PLANT", "TRAIN", "CRANE", "BRICK", "SHINE",
            "GHOST", "FLAME", "CLOUD", "STORM", "APPLE"
    };

    public static final int WORD_LENGTH = 5;
    public static final int MAX_GUESSES = 5;
    public static final int CORRECT = 1;
    public static final int PRESENT = 2;
    public static final int NOTPRESENT = 3;
    private String solution = "";
    private int guessCount = 0;
    private boolean won = false;

    // Normal game with random word
    public WordleGame() {
        Random random = new Random();
        int index = random.nextInt(WORDS.length);
        this.solution = WORDS[index];
    }

    // Game with a chosen word for testing
    public WordleGame(String solution) {
        this.solution = solution.toUpperCase();
    }

    public String validate(String guess){
        if(guess == null || guess.trim().isEmpty()){
            return "empty";
        }
        if(guess.length() != WORD_LENGTH){
            return "length";
        }

        return "none";
    }

    public int[] submitGuess(String guess){
        guess = guess.trim().toUpperCase();

        int[] result = new int[WORD_LENGTH];
        int[] counts = new int[26];

        for(int i = 0; i < WORD_LENGTH; i++){
            if(guess.charAt(i) == solution.charAt(i)){
                result[i] = CORRECT;
            } else {
                counts[solution.charAt(i) - 65]++;
            }
        }

        for(int i = 0; i < WORD_LENGTH; i++){

            if(result[i] != 0){
                continue;
            }

            int letter = guess.charAt(i) - 65;
            if(counts[letter] > 0){
                result[i] = PRESENT;
                counts[letter]--;
            } else {
                result[i] = NOTPRESENT;
            }
        }

        guessCount++;
        if(guess.equalsIgnoreCase(solution)){
            won = true;
        }
        return result;
    }

    public int getGuessCount() {
        return guessCount;
    }

    public int getGuessesRemaining() {
        return MAX_GUESSES - guessCount;
    }

    public boolean isWon() {
        return won;
    }

    public boolean isOver(){
        return won || guessCount >= MAX_GUESSES;
    }

    public String getSolution() {
        return solution;
    }

}
