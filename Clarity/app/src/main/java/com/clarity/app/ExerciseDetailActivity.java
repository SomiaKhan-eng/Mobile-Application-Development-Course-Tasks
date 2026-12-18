package com.clarity.app;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Locale;

/** Exercise screen: data from Intent, a countdown timer built with Handler, and a big confirmation. */
public class ExerciseDetailActivity extends AppCompatActivity {

    private TextView tvTimer;
    private Button btnStart;
    private View layoutDone;

    private final Handler handler = new Handler(Looper.getMainLooper());
    private int secondsLeft;
    private boolean running = false;

    // Runs once every second
    private final Runnable tick = new Runnable() {
        @Override
        public void run() {
            if (secondsLeft > 0) {
                secondsLeft--;
                updateTimerText();
                handler.postDelayed(this, 1000);
            } else {
                running = false;
                showDone();
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_exercise_detail);

        // Receive data from the Tools list
        String title = getIntent().getStringExtra("title");
        String difficulty = getIntent().getStringExtra("difficulty");
        String subtype = getIntent().getStringExtra("subtype");
        int minutes = getIntent().getIntExtra("minutes", 10);
        String rule = getIntent().getStringExtra("rule");
        String steps = getIntent().getStringExtra("steps");

        ((TextView) findViewById(R.id.tvExTitle)).setText(title);
        ((TextView) findViewById(R.id.tvExMeta)).setText(difficulty + "  -  " + minutes + " min  -  " + subtype);
        ((TextView) findViewById(R.id.tvExRule)).setText(rule);
        ((TextView) findViewById(R.id.tvExSteps)).setText(steps);

        tvTimer = findViewById(R.id.tvTimer);
        btnStart = findViewById(R.id.btnStartTimer);
        layoutDone = findViewById(R.id.layoutDone);

        secondsLeft = minutes * 60;
        updateTimerText();

        btnStart.setOnClickListener(v -> startTimer());
        findViewById(R.id.btnFinish).setOnClickListener(v -> {
            handler.removeCallbacks(tick);
            running = false;
            showDone();
        });
        findViewById(R.id.btnBackEx).setOnClickListener(v -> finish());
        findViewById(R.id.btnDoneClose).setOnClickListener(v -> finish());
    }

    private void startTimer() {
        if (running) return;
        running = true;
        btnStart.setEnabled(false);
        btnStart.setText("In progress...");
        handler.postDelayed(tick, 1000);
    }

    private void updateTimerText() {
        tvTimer.setText(String.format(Locale.getDefault(), "%02d:%02d", secondsLeft / 60, secondsLeft % 60));
    }

    private void showDone() {
        layoutDone.setVisibility(View.VISIBLE);
        Toast.makeText(this, "Well done! Exercise complete", Toast.LENGTH_SHORT).show();
    }

    // Lab 4 lifecycle: pause the timer when the screen is hidden, continue when it returns
    @Override
    protected void onPause() {
        super.onPause();
        handler.removeCallbacks(tick);
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (running && secondsLeft > 0) {
            handler.postDelayed(tick, 1000);
        }
    }
}
