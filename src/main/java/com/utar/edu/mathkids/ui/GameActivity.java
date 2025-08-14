package com.utar.edu.mathkids.ui;

import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.utar.edu.mathkids.databinding.ActivityGameBinding;
import com.utar.edu.mathkids.logic.BaseGame;
import com.utar.edu.mathkids.logic.CountingGame;
import com.utar.edu.mathkids.logic.MissingNumberGame;
import com.utar.edu.mathkids.logic.RecognitionGame;

public class GameActivity extends AppCompatActivity {
    private ActivityGameBinding b;
    private BaseGame game;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityGameBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        setSupportActionBar(b.topAppBar);

        // Back button in toolbar + system back
        b.topAppBar.setNavigationOnClickListener(v -> confirmExit());
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback(true) {
            @Override public void handleOnBackPressed() { confirmExit(); }
        });

        // Optional big back button
        b.btnBack.setOnClickListener(v -> confirmExit());

        int topic = getIntent().getIntExtra(TopicActivity.EXTRA_TOPIC, 0);
        int level = getIntent().getIntExtra(TopicActivity.EXTRA_LEVEL, 1);

        switch (topic) {
            case TopicActivity.TOPIC_RECOGNITION: game = new RecognitionGame(level); break;
            case TopicActivity.TOPIC_MISSING: game = new MissingNumberGame(level); break;
            default: game = new CountingGame(level);
        }

        renderQuestion();

        b.optionA.setOnClickListener(v -> checkAnswer(0));
        b.optionB.setOnClickListener(v -> checkAnswer(1));
        b.optionC.setOnClickListener(v -> checkAnswer(2));

        b.btnNext.setOnClickListener(v -> {
            game.nextQuestion();
            renderQuestion();
        });
    }

    private void renderQuestion() {
        BaseGame.Q q = game.current();
        b.txtTitle.setText(q.title);
        b.txtPrompt.setText(q.prompt);
        b.txtObjects.setText(q.objectsVisual == null ? "" : q.objectsVisual);
        b.optionA.setText(q.options[0]);
        b.optionB.setText(q.options[1]);
        b.optionC.setText(q.options[2]);
        b.txtScore.setText("Score: " + game.getScore() + "   Q" + (game.getIndex() + 1));
    }

    private void checkAnswer(int idx) {
        boolean ok = game.check(idx);
        Toast.makeText(this, ok ? "Great job!" : "Try again!", Toast.LENGTH_SHORT).show();
        renderQuestion();
    }

    private void confirmExit() {
        new AlertDialog.Builder(this)
                .setTitle("Leave game?")
                .setMessage("Do you want to go back to topics? Your current score will be lost.")
                .setPositiveButton("Yes", (d, w) -> finish())
                .setNegativeButton("No", null)
                .show();
    }
}
