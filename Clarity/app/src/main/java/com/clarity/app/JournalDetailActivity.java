package com.clarity.app;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.clarity.app.models.JournalEntry;
import com.google.firebase.firestore.FirebaseFirestore;

/** Lab 8 + 12: READ one entry (data from Intent), EDIT, and DELETE with an AlertDialog. */
public class JournalDetailActivity extends AppCompatActivity {

    private TextView tvTitle, tvDate, tvMood, tvSuds, tvContent;
    private String id;
    private String title, content, mood;
    private int suds;
    private long date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_journal_detail);

        tvTitle = findViewById(R.id.tvDetailTitle);
        tvDate = findViewById(R.id.tvDetailDate);
        tvMood = findViewById(R.id.tvDetailMood);
        tvSuds = findViewById(R.id.tvDetailSuds);
        tvContent = findViewById(R.id.tvDetailContent);

        // Receive the selected record with getStringExtra()
        id = getIntent().getStringExtra("id");
        title = getIntent().getStringExtra("title");
        content = getIntent().getStringExtra("content");
        mood = getIntent().getStringExtra("mood");
        suds = getIntent().getIntExtra("suds", 0);
        date = getIntent().getLongExtra("date", 0);
        showEntry();

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnEdit).setOnClickListener(v -> openEdit());
        findViewById(R.id.btnDelete).setOnClickListener(v -> confirmDelete());
    }

    private void showEntry() {
        tvTitle.setText(title);
        tvDate.setText(MoodHelper.formatDate(date));
        tvMood.setText(MoodHelper.emoji(mood) + "  " + mood);
        tvSuds.setText("Distress: " + suds + " / 10");
        tvContent.setText(content);
    }

    /** Lab 4: lifecycle callback. After editing, the screen comes back here, so we reload the entry. */
    @Override
    protected void onResume() {
        super.onResume();
        if (id == null) return;
        FirebaseFirestore.getInstance().collection("journals").document(id).get()
                .addOnSuccessListener(doc -> {
                    if (doc.exists()) {
                        JournalEntry e = JournalEntry.fromDoc(doc);
                        title = e.getTitle();
                        content = e.getContent();
                        mood = e.getMood();
                        suds = e.getSuds();
                        date = e.getDate();
                        showEntry();
                    }
                });
    }

    private void openEdit() {
        Intent intent = new Intent(this, AddEditJournalActivity.class);
        intent.putExtra("id", id);
        intent.putExtra("title", title);
        intent.putExtra("content", content);
        intent.putExtra("mood", mood);
        intent.putExtra("suds", suds);
        intent.putExtra("date", date);
        startActivity(intent);
    }

    /** DELETE only after the user confirms in an AlertDialog. */
    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Delete entry?")
                .setMessage("This entry will be deleted permanently.")
                .setPositiveButton("Delete", (dialog, which) ->
                        FirebaseFirestore.getInstance().collection("journals").document(id).delete()
                                .addOnSuccessListener(unused -> {
                                    Toast.makeText(this, "Entry deleted", Toast.LENGTH_SHORT).show();
                                    finish();
                                })
                                .addOnFailureListener(e ->
                                        Toast.makeText(this, "Could not delete entry", Toast.LENGTH_SHORT).show()))
                .setNegativeButton("Cancel", null)
                .show();
    }
}
