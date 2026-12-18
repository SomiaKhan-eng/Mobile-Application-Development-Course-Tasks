package com.clarity.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

/** Short assessment: one question at a time (single-task layout). Result goes to ResultActivity with Intent extras. */
public class QuizActivity extends AppCompatActivity {

    private final String[] questions = {
            "I check locks, stoves or switches more than once before I feel sure.",
            "Even after checking, I worry that I forgot something.",
            "I wash my hands or clean things more than I need to.",
            "I feel uneasy touching shared surfaces like door handles.",
            "Unwanted thoughts keep coming back and are hard to stop.",
            "I replay past events in my mind to make sure I did nothing wrong."
    };
    // 0 = Checking, 1 = Contamination, 2 = Overthinking
    private final int[] category = {0, 0, 1, 1, 2, 2};
    private final int[] scores = new int[3];
    private int index = 0;

    private TextView tvProgress, tvQuestion;
    private ProgressBar quizProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        tvProgress = findViewById(R.id.tvProgress);
        tvQuestion = findViewById(R.id.tvQuestion);
        quizProgress = findViewById(R.id.quizProgress);
        Button btnNever = findViewById(R.id.btnNever);
        Button btnSometimes = findViewById(R.id.btnSometimes);
        Button btnOften = findViewById(R.id.btnOften);

        btnNever.setOnClickListener(v -> answer(0));
        btnSometimes.setOnClickListener(v -> answer(1));
        btnOften.setOnClickListener(v -> answer(2));

        showQuestion();
    }

    private void showQuestion() {
        tvProgress.setText("Question " + (index + 1) + " of " + questions.length);
        quizProgress.setProgress(index + 1);
        tvQuestion.setText(questions[index]);
    }

    private void answer(int value) {
        scores[category[index]] += value;
        index++;
        if (index < questions.length) {
            showQuestion();
        } else {
            showResult();
        }
    }

    private void showResult() {
        // The highest score decides the profile (first one wins a tie)
        int best = 0;
        for (int i = 1; i < scores.length; i++) {
            if (scores[i] > scores[best]) best = i;
        }
        String subtype = (best == 0) ? SubtypeInfo.CHECKING
                : (best == 1) ? SubtypeInfo.CONTAMINATION : SubtypeInfo.OVERTHINKING;

        // Lab 5 / 8: send data to the next screen with putExtra()
        Intent intent = new Intent(this, ResultActivity.class);
        intent.putExtra("subtype", subtype);
        intent.putExtra("checking", scores[0]);
        intent.putExtra("contamination", scores[1]);
        intent.putExtra("overthinking", scores[2]);
        startActivity(intent);
        finish();
    }
}
