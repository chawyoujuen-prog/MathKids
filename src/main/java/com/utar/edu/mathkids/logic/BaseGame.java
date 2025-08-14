package com.utar.edu.mathkids.logic;

import java.util.Random;

public abstract class BaseGame {
    public static class Q {
        public String title;        // Topic title
        public String prompt;       // Question text
        public String[] options;    // 3 options
        public int answerIndex;     // 0..2
        public String objectsVisual; // for counting (emoji row), else null
    }

    protected final Random rnd = new Random();
    protected int level;             // 1 or 2
    protected int low = 0;
    protected int high = 10;         // inclusive for level 1; level 2 updates to 20
    private int score = 0;
    private int index = 0;
    protected Q current;

    public BaseGame(int level) {
        this.level = level;
        if (level == 2) high = 20;
        nextQuestion();
    }

    public int getScore() { return score; }
    public int getIndex() { return index; }

    public Q current() { return current; }

    public void nextQuestion() {
        index++;
        current = makeQuestion();
    }

    public boolean check(int chosen) {
        boolean ok = chosen == current.answerIndex;
        if (ok) score++;
        return ok;
    }

    protected int randInt(int a, int b) {
        return a + rnd.nextInt(b - a + 1);
    }

    protected abstract Q makeQuestion();
}
