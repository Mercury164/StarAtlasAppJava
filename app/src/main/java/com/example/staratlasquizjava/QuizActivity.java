package com.example.staratlasquizjava;

import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class QuizActivity extends AppCompatActivity {

    private final List<Question> quiz = new ArrayList<>();
    private int idx = 0;
    private int score = 0;

    private TextView tvTopLeft;
    private TextView tvTopRight;
    private ImageView ivImage;
    private TextView tvObjectName;
    private LinearLayout optionsContainer;

    private final Handler ui = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvTopLeft = findViewById(R.id.tvTopLeft);
        tvTopRight = findViewById(R.id.tvTopRight);
        ivImage = findViewById(R.id.ivImage);
        tvObjectName = findViewById(R.id.tvObjectName);
        optionsContainer = findViewById(R.id.optionsContainer);

        List<Question> all = QuestionRepository.load(this);
        Collections.shuffle(all, new Random(System.currentTimeMillis()));
        int take = Math.min(10, all.size());
        for (int i = 0; i < take; i++) quiz.add(all.get(i));

        show();
    }

    private void show() {
        Question q = quiz.get(idx);

        tvTopLeft.setText("Вопрос " + (idx + 1) + " из " + quiz.size());
        tvTopRight.setText("Счёт: " + score);
        tvObjectName.setText(q.title);

        try {
            ivImage.setImageBitmap(BitmapFactory.decodeStream(getAssets().open("images/" + q.image)));
        } catch (Exception e) {
            ivImage.setImageDrawable(null);
        }

        optionsContainer.removeAllViews();

        for (int i = 0; i < q.options.size(); i++) {
            final int optIndex = i;

            MaterialButton btn = new MaterialButton(this, null, com.google.android.material.R.attr.materialButtonStyle);
            btn.setText(q.options.get(i));
            btn.setTextColor(getColor(R.color.text));
            btn.setBackgroundTintList(getColorStateList(R.color.btnDark));
            btn.setCornerRadius(dp(12));
            btn.setAllCaps(false);
            btn.setTextSize(14);

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT, dp(44)
            );
            lp.topMargin = dp(10);
            btn.setLayoutParams(lp);

            btn.setOnClickListener(v -> {
                if (optIndex == q.correctIndex) score++;
                disableOptions();
                ui.postDelayed(this::next, 180);
            });

            optionsContainer.addView(btn);
        }
    }

    private int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    private void disableOptions() {
        for (int i = 0; i < optionsContainer.getChildCount(); i++) {
            optionsContainer.getChildAt(i).setEnabled(false);
        }
    }

    private void next() {
        if (idx < quiz.size() - 1) {
            idx++;
            show();
        } else {
            Intent i = new Intent(this, ResultActivity.class);
            i.putExtra("score", score);
            i.putExtra("total", quiz.size());
            startActivity(i);
            finish();
        }
    }
}
