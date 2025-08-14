package com.utar.edu.mathkids;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.utar.edu.mathkids.databinding.ActivityMainBinding;
import com.utar.edu.mathkids.ui.TopicActivity;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding b;

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        b = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(b.getRoot());

        b.btnStart.setOnClickListener(v ->
                startActivity(new Intent(this, TopicActivity.class))
        );
    }
}
