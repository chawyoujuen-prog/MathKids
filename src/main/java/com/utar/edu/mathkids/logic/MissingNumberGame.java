package com.utar.edu.mathkids.logic;

import com.utar.edu.mathkids.data.NumberWords;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class MissingNumberGame extends BaseGame {
    public MissingNumberGame(int level) { super(level); }

    @Override protected Q makeQuestion() {
        Q q = new Q();
        q.title = "Missing Number";
        q.objectsVisual = null;

        // Two simple patterns: +1 (sequence) or +2 (even pattern)
        int type = randInt(0, 1); // 0: +1, 1: +2
        int step = type == 0 ? 1 : 2;
        int start = randInt(low, Math.max(low, high - step * 4));

        int[] seq = new int[] { start, start + step, start + step*2, start + step*3, start + step*4 };

        // pick a missing index
        int missIdx = randInt(0, 4);
        int answer = seq[missIdx];

        StringBuilder series = new StringBuilder();
        for (int i = 0; i < seq.length; i++) {
            if (i == missIdx) series.append(" __ ");
            else series.append(seq[i]);
            if (i < seq.length - 1) series.append(", ");
        }
        q.prompt = "Fill the missing number: " + series;

        q.options = new String[3];
        Set<Integer> used = new HashSet<>();
        q.answerIndex = randInt(0, 2);
        q.options[q.answerIndex] = String.valueOf(answer);
        used.add(answer);

        for (int i = 0; i < 3; i++) {
            if (q.options[i] == null) {
                int d;
                do { d = randInt(low, high); } while (used.contains(d));
                used.add(d);
                q.options[i] = String.valueOf(d);
            }
        }
        return q;
    }
}
