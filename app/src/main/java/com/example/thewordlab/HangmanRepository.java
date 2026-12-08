package com.example.thewordlab;

import android.content.Context;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class HangmanRepository {

    private static List<String> answers = new ArrayList<>();
    private static final Random random = new Random();

    public static void wordLists(Context context) {
        if (answers.isEmpty()) {
            answers = readWords(context, R.raw.hangman_words);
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
    public static String randomAnswer() {
        return answers.get(random.nextInt(answers.size()));
    }

}
