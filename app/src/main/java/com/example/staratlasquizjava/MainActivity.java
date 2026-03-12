package com.example.staratlasquizjava;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        MaterialButton start = findViewById(R.id.btnStart);
        start.setOnClickListener(v -> startActivity(new Intent(this, QuizActivity.class)));
    }
}
