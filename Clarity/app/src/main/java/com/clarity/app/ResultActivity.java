package com.clarity.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

/** Shows the profile result (data received with getStringExtra / getIntExtra) and saves it. */
public class ResultActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_result);

        // Receive data from QuizActivity
        String subtype = getIntent().getStringExtra("subtype");
        int checking = getIntent().getIntExtra("checking", 0);
        int contamination = getIntent().getIntExtra("contamination", 0);
        int overthinking = getIntent().getIntExtra("overthinking", 0);
        if (subtype == null) subtype = "";

        ((TextView) findViewById(R.id.tvProfileName)).setText(SubtypeInfo.profileName(subtype));
        ((TextView) findViewById(R.id.tvProfileDesc)).setText(SubtypeInfo.description(subtype));
        ((TextView) findViewById(R.id.tvScoreChecking)).setText("Checking: " + checking + " / 4");
        ((TextView) findViewById(R.id.tvScoreContamination)).setText("Contamination: " + contamination + " / 4");
        ((TextView) findViewById(R.id.tvScoreOverthinking)).setText("Overthinking: " + overthinking + " / 4");

        saveProfile(subtype);

        Button btnStart = findViewById(R.id.btnStart);
        btnStart.setOnClickListener(v -> {
            Intent intent = new Intent(this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }

    /** Saves the profile in SharedPreferences (fast access) and Firestore (cloud). */
    private void saveProfile(String subtype) {
        SharedPreferences prefs = getSharedPreferences(Prefs.FILE, MODE_PRIVATE);
        prefs.edit().putString(Prefs.KEY_SUBTYPE, subtype).apply();

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) return;

        Map<String, Object> data = new HashMap<>();
        data.put("subtype", subtype);
        FirebaseFirestore.getInstance().collection("users").document(user.getUid())
                .set(data, SetOptions.merge())
                .addOnSuccessListener(unused -> Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show())
                .addOnFailureListener(e -> Toast.makeText(this, "Could not save profile online", Toast.LENGTH_SHORT).show());
    }
}
