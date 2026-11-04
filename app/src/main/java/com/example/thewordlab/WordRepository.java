package com.example.thewordlab;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

public class WordRepository {

    private static Set<String> validWords = new HashSet<>();
    private static List<String> answers = new ArrayList<>();
    private static final Random random = new Random();

    //Method called on creation to initialize word lists
    public static void wordLists(Context context) {
        if (answers.isEmpty()) {
            answers = readWords(context, R.raw.shuffled_real_wordles);
            validWords.addAll(readWords(context, R.raw.valid_wordle_words));
        }
    }

    //Word lists initialization method
    private static List<String> readWords(Context context, int resId) {
        List<String> words = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(context.getResources().openRawResource(resId)))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String word = line.trim().toLowerCase();
                words.add(word);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return words;
    }

    //Returns a random answer from the answer list
    public static String randomAnswer() {
        return answers.get(random.nextInt(answers.size()));
    }

    //Checks if the submitted guess is in the valid words hashset
    public static boolean isValid(String guess) {
        return validWords.contains(guess.trim().toLowerCase());
    }
}
