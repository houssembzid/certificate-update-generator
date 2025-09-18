package com.solvians.showcase.generator;

import java.util.concurrent.ThreadLocalRandom;

public class ISINGenerator {
    public String generateISIN() {
        StringBuilder isin = new StringBuilder();

        isin.append(randomUpperCaseLetter());
        isin.append(randomUpperCaseLetter());
        for (int i = 0; i < 9; i++) {

            isin.append(randomAlphaNum());
        }
        int checkDigit = ThreadLocalRandom.current().nextInt(0, 10);
        isin.append(checkDigit);

        return isin.toString();

    }

    private char randomUpperCaseLetter() {
        String letters = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
        int index = ThreadLocalRandom.current().nextInt(letters.length());
        return letters.charAt(index);
    }

    private char randomAlphaNum() {
        ThreadLocalRandom random = ThreadLocalRandom.current();
        int r = random.nextInt(36);

        if (r < 26) {
            char letter = (char) ('A' + r);
            return letter;
        } else {
            char digit = (char) ('0' + (r - 26));
            return digit;
        }
    }
}

