package com.clarity.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

/** Lab 5 + Lab 11: Login with input validation and Firebase Authentication. */
public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private CheckBox cbRemember;
    private Button btnLogin;
    private ProgressBar progress;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        mAuth = FirebaseAuth.getInstance();
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRemember);
        btnLogin = findViewById(R.id.btnLogin);
        progress = findViewById(R.id.progressLogin);
        TextView tvGoSignUp = findViewById(R.id.tvGoSignUp);

        btnLogin.setOnClickListener(v -> loginUser());
        tvGoSignUp.setOnClickListener(v -> startActivity(new Intent(this, SignUpActivity.class)));
    }

    private void loginUser() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // ----- Validation -----
        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etEmail.setError("Enter a valid email");
            return;
        }
        if (password.length() < 6) {
            etPassword.setError("Password must be at least 6 characters");
            return;
        }

        progress.setVisibility(View.VISIBLE);
        btnLogin.setEnabled(false);

        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                loadProfileAndContinue();
            } else {
                progress.setVisibility(View.GONE);
                btnLogin.setEnabled(true);
                Toast.makeText(this, "Login failed: wrong email or password", Toast.LENGTH_LONG).show();
            }
        });
    }

    /** Reads the user's profile from Firestore, saves it in SharedPreferences, then opens the app. */
    private void loadProfileAndContinue() {
        SharedPreferences prefs = getSharedPreferences(Prefs.FILE, MODE_PRIVATE);
        prefs.edit().putBoolean(Prefs.KEY_REMEMBER, cbRemember.isChecked()).apply();

        String uid = mAuth.getCurrentUser().getUid();
        FirebaseFirestore.getInstance().collection("users").document(uid).get()
                .addOnSuccessListener(doc -> {
                    String subtype = "";
                    if (doc.exists()) {
                        String name = doc.getString("name");
                        String country = doc.getString("country");
                        String st = doc.getString("subtype");
                        subtype = (st == null) ? "" : st;
                        prefs.edit()
                                .putString(Prefs.KEY_NAME, name == null ? "" : name)
                                .putString(Prefs.KEY_COUNTRY, country == null ? "" : country)
                                .putString(Prefs.KEY_SUBTYPE, subtype)
                                .apply();
                    }
                    Toast.makeText(this, "Welcome back!", Toast.LENGTH_SHORT).show();
                    openNext(subtype);
                })
                .addOnFailureListener(e -> {
                    Toast.makeText(this, "Logged in (profile could not be loaded)", Toast.LENGTH_SHORT).show();
                    openNext(prefs.getString(Prefs.KEY_SUBTYPE, ""));
                });
    }

    private void openNext(String subtype) {
        Intent intent;
        if (subtype == null || subtype.isEmpty()) {
            intent = new Intent(this, QuizActivity.class);   // first time: take the assessment
        } else {
            intent = new Intent(this, MainActivity.class);
        }
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
