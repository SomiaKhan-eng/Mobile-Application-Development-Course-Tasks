package com.clarity.app;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

/** Lab 12: CREATE and UPDATE. One form is used for both (edit mode is pre-filled from Intent extras). */
public class AddEditJournalActivity extends AppCompatActivity {

    private EditText etTitle, etContent;
    private TextView tvSuds;
    private Button[] moodButtons;
    private String selectedMood = "";
    private int suds = 5;
    private String entryId = null;   // null = new entry, not null = editing
    private long originalDate = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit_journal);

        TextView tvFormTitle = findViewById(R.id.tvFormTitle);
        etTitle = findViewById(R.id.etTitle);
        etContent = findViewById(R.id.etContent);
        tvSuds = findViewById(R.id.tvSuds);
        Button btnSave = findViewById(R.id.btnSave);
        Button btnCancel = findViewById(R.id.btnCancel);
        Button btnMinus = findViewById(R.id.btnMinus);
        Button btnPlus = findViewById(R.id.btnPlus);

        // Mood buttons
        moodButtons = MoodHelper.findButtons(getWindow().getDecorView());
        for (int i = 0; i < moodButtons.length; i++) {
            final String mood = MoodHelper.MOODS[i];
            moodButtons[i].setOnClickListener(v -> {
                selectedMood = mood;
                MoodHelper.highlight(this, moodButtons, selectedMood);
            });
        }

        // Edit mode: receive the old values with getStringExtra()
        entryId = getIntent().getStringExtra("id");
        if (entryId != null) {
            tvFormTitle.setText("Edit entry");
            btnSave.setText("Save changes");
            etTitle.setText(getIntent().getStringExtra("title"));
            etContent.setText(getIntent().getStringExtra("content"));
            selectedMood = getIntent().getStringExtra("mood");
            if (selectedMood == null) selectedMood = "";
            suds = getIntent().getIntExtra("suds", 5);
            originalDate = getIntent().getLongExtra("date", System.currentTimeMillis());
        }
        MoodHelper.highlight(this, moodButtons, selectedMood);
        tvSuds.setText(String.valueOf(suds));

        btnMinus.setOnClickListener(v -> {
            if (suds > 0) suds--;
            tvSuds.setText(String.valueOf(suds));
        });
        btnPlus.setOnClickListener(v -> {
            if (suds < 10) suds++;
            tvSuds.setText(String.valueOf(suds));
        });

        btnSave.setOnClickListener(v -> saveEntry());
        btnCancel.setOnClickListener(v -> finish());
    }

    private void saveEntry() {
        String title = etTitle.getText().toString().trim();
        String content = etContent.getText().toString().trim();

        // ----- Validation -----
        if (title.isEmpty()) {
            etTitle.setError("Title is required");
            return;
        }
        if (title.length() > 60) {
            etTitle.setError("Title is too long (max 60 characters)");
            return;
        }
        if (content.length() < 5) {
            etContent.setError("Please write at least 5 characters");
            return;
        }
        if (selectedMood.isEmpty()) {
            Toast.makeText(this, "Please choose a mood", Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            Toast.makeText(this, "Please log in again", Toast.LENGTH_SHORT).show();
            return;
        }

        FirebaseFirestore db = FirebaseFirestore.getInstance();

        // Data to save (field name -> value)
        Map<String, Object> entry = new HashMap<>();
        entry.put("title", title);
        entry.put("content", content);
        entry.put("mood", selectedMood);
        entry.put("suds", suds);

        if (entryId == null) {
            // CREATE: add a new document
            entry.put("uid", user.getUid());
            entry.put("date", System.currentTimeMillis());
            db.collection("journals").add(entry)
                    .addOnSuccessListener(ref -> {
                        Toast.makeText(this, "Entry saved", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Could not save entry", Toast.LENGTH_SHORT).show());
        } else {
            // UPDATE: change the existing document
            db.collection("journals").document(entryId).update(entry)
                    .addOnSuccessListener(unused -> {
                        Toast.makeText(this, "Entry updated", Toast.LENGTH_SHORT).show();
                        finish();
                    })
                    .addOnFailureListener(e ->
                            Toast.makeText(this, "Could not update entry", Toast.LENGTH_SHORT).show());
        }
    }
}
