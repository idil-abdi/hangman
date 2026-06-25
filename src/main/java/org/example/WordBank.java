package org.example;

import java.util.Random;

public class WordBank {
    private Random random = new Random();
    private String[] words = {
            "elephant",
            "computer",
            "java",
            "program",
            "deceive",
            "brave",
            "answer",
            "minute",
            "yak",
            "baby",
            "fetch",
            "observation",
            "powder",
            "incompetent",
            "identify,"
    };

    public void getRandomWord() {
        int randomInx = random.nextInt(words.length);
        String randomWord = words[randomInx];
        System.out.println("Random Word: " + randomWord.toUpperCase());
    }
}
