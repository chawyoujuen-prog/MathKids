package com.utar.edu.mathkids.logic;

import java.util.HashSet;
import java.util.Set;

public class CountingGame extends BaseGame {
    public CountingGame(int level) { super(level); }

    @Override protected Q makeQuestion() {
        Q q = new Q();
        q.title = "Counting";
        int count = randInt(low, high);
        // Use simple emoji objects for visual counting
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < count; i++) sb.append("🍎");
        q.objectsVisual = sb.toString();

        q.prompt = "How many apples?";
        // build options
        q.options = new String[3];
        Set<Integer> used = new HashSet<>();
        q.answerIndex = randInt(0, 2);
        q.options[q.answerIndex] = String.valueOf(count);
        used.add(count);
        for (int i = 0; i < 3; i++) {
            if (q.options[i] == null) {
                int distractor;
                do { distractor = randInt(low, high); } while (used.contains(distractor));
                used.add(distractor);
                q.options[i] = String.valueOf(distractor);
            }
        }
        return q;
    }
}
