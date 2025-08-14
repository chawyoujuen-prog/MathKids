package com.utar.edu.mathkids.data;

public class NumberWords {
    private static final String[] WORDS_0_20 = {
            "zero","one","two","three","four","five","six","seven","eight","nine","ten",
            "eleven","twelve","thirteen","fourteen","fifteen","sixteen","seventeen","eighteen","nineteen","twenty"
    };

    public static String toWord(int n) {
        if (n >= 0 && n <= 20) return WORDS_0_20[n];
        if (n < 0 || n > 99) return String.valueOf(n);
        String[] tens = {"", "", "twenty","thirty","forty","fifty","sixty","seventy","eighty","ninety"};
        if (n < 30) return "twenty-" + WORDS_0_20[n-20];
        int t = n / 10, u = n % 10;
        return u == 0 ? tens[t] : tens[t] + "-" + WORDS_0_20[u];
    }
}
