package com.utar.edu.mathkids.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.RadioGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.utar.edu.mathkids.databinding.ActivityTopicBinding;

public class TopicActivity extends AppCompatActivity {
    public static final String EXTRA_TOPIC = "topic";
    public static final String EXTRA_LEVEL = "level";
    // Topics
    public static final int TOPIC_COUNTING = 0;
    public static final int TOPIC_RECOGNITION = 1;
    public static final int TOPIC_MISSING = 2;

    private ActivityTopicBinding b;
    private int level = 1;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityTopicBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        // Level chooser (1: 0–10, 2: 0–20)
        b.levelGroup.setOnCheckedChangeListener((RadioGroup g, int id) -> {
            level = (id == b.rbLevel2.getId()) ? 2 : 1;
        });

        b.cardCounting.setOnClickListener(v -> openGame(TOPIC_COUNTING));
        b.cardRecognition.setOnClickListener(v -> openGame(TOPIC_RECOGNITION));
        b.cardMissing.setOnClickListener(v -> openGame(TOPIC_MISSING));
    }

    private void openGame(int topic) {
        Intent i = new Intent(this, GameActivity.class);
        i.putExtra(EXTRA_TOPIC, topic);
        i.putExtra(EXTRA_LEVEL, level);
        startActivity(i);
    }
}
