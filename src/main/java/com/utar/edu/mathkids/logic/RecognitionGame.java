package com.utar.edu.mathkids.logic;

import com.utar.edu.mathkids.data.NumberWords;
import java.util.HashSet;
import java.util.Set;

public class RecognitionGame extends BaseGame {
    public RecognitionGame(int level) { super(level); }

    @Override protected Q makeQuestion() {
        Q q = new Q();
        q.title = "Number Recognition";
        int n = randInt(low, high);
        q.prompt = "Which word matches the number: " + n + "?";
        q.objectsVisual = null;

        q.options = new String[3];
        Set<Integer> used = new HashSet<>();
        q.answerIndex = randInt(0, 2);
        q.options[q.answerIndex] = NumberWords.toWord(n);
        used.add(n);
        for (int i = 0; i < 3; i++) {
            if (q.options[i] == null) {
                int d;
                do { d = randInt(low, high); } while (used.contains(d));
                used.add(d);
                q.options[i] = NumberWords.toWord(d);
            }
        }
        return q;
    }
}
