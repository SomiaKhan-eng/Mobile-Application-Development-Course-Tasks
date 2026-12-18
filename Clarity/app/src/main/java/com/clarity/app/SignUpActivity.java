package com.clarity.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

/** Lab 5 + Lab 11: Sign up with validation, Firebase Auth, and profile saved in Firestore. */
public class SignUpActivity extends AppCompatActivity {

    private EditText etName, etEmail, etCountry, etPassword, etConfirm;
    private Button btnSignUp;
    private ProgressBar progress;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        mAuth = FirebaseAuth.getInstance();
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etCountry = findViewById(R.id.etCountry);
        etPassword = findViewById(R.id.etPassword);
        etConfirm = findViewById(R.id.etConfirm);
        btnSignUp = findViewById(R.id.btnSignUp);
        progress = findViewById(R.id.progressSignUp);
        TextView tvGoLogin = findViewById(R.id.tvGoLogin);

        btnSignUp.setOnClickListener(v -> registerUser());
        tvGoLogin.setOnClickListener(v -> finish());   // back to Login
    }

    private void registerUser() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String country = etCountry.getText().toString().trim();
        String password = etPassword.getText().toString().trim();
        String confirm = etConfirm.getText().toString().trim();

        // ----- Validation -----
        if (name.isEmpty()) {
            etName.setError("Name is required");
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            return;
        }
        if (country.isEmpty()) {
            etCountry.setError("Country is required");
            return;
        }
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            return;
        }
        if (!password.equals(confirm)) {
            etConfirm.setError("Passwords do not match");
            return;
        }

        progress.setVisibility(View.VISIBLE);
        btnSignUp.setEnabled(false);

        mAuth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                saveProfile(name, email, country);
            } else {
                progress.setVisibility(View.GONE);
                btnSignUp.setEnabled(true);
                String msg = (task.getException() != null) ? task.getException().getMessage() : "Sign up failed";
                Toast.makeText(this, msg, Toast.LENGTH_LONG).show();
            }
        });
    }

    /** Saves the user profile in Firestore (collection "users", document = user id). */
    private void saveProfile(String name, String email, String country) {
        String uid = mAuth.getCurrentUser().getUid();

        Map<String, Object> user = new HashMap<>();
        user.put("name", name);
        user.put("email", email);
        user.put("country", country);
        user.put("subtype", "");
        user.put("createdAt", System.currentTimeMillis());

        SharedPreferences prefs = getSharedPreferences(Prefs.FILE, MODE_PRIVATE);
        prefs.edit()
                .putString(Prefs.KEY_NAME, name)
                .putString(Prefs.KEY_COUNTRY, country)
                .putString(Prefs.KEY_SUBTYPE, "")
                .putBoolean(Prefs.KEY_REMEMBER, true)
                .apply();

        FirebaseFirestore.getInstance().collection("users").document(uid).set(user)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(this, "Account created!", Toast.LENGTH_SHORT).show();
                    openQuiz();
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Account created, but profile was not saved", Toast.LENGTH_LONG).show();
                    openQuiz();
                });
    }

    private void openQuiz() {
        Intent intent = new Intent(this, QuizActivity.class);
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
