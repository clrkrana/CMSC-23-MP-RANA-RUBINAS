// Stage 4: PrizeLadder Class
// Goal: A class that knows the prize for each level, the "safe levels", and what value the player keep after a wrong answer.

package com.example.cmsc23mpranarubinas.model;

import java.util.Locale; // Java import for currency symbols and thousand separators

// Fields
public class PrizeLadder {
    public static final String CURRENCY = "₱";

    private static final int[] PRIZES = {
            1000, 2000, 3000, 5000, 10000, 20000, 30000, 40000, 50000, 100000, 200000, 300000, 500000, 1000000, 2000000
    };

    // Safe Levels [Question 5 (Index 4) and Question 10 (Index 9)]
    private static final int[] SAFE_LEVELS = {4, 9};

    public static final int LEVEL_COUNT = PRIZES.length;


    // Methods
    public static int getPrize(int levelIndex) {
        return PRIZES[levelIndex];
    }

    public static boolean isSafeLevel(int levelIndex) {
        for (int safe : SAFE_LEVELS) {
            if (safe == levelIndex) {
                return true;
            }
        }
        return false;
    }

    public static int getSafePrize(int failedIndex) {
        int prize = 0;
        for (int safe : SAFE_LEVELS) {
            if (safe < failedIndex) {
                prize = PRIZES[safe];
            }
        }
        return prize;
    }

    public static String formatAmount(int amount) {
        return CURRENCY + String.format(Locale.US, "%,d", amount);
    }
}