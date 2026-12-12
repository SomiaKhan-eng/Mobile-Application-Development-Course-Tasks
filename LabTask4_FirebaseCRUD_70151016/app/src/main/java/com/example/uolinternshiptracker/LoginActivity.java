package com.example.uolinternshiptracker;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    CheckBox cbRemember;
    Button btnLogin;
    TextView tvCreate;

    FirebaseAuth auth;
    SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        auth = FirebaseAuth.getInstance();

        // already signed in? go straight to the list
        if (auth.getCurrentUser() != null) {
            goToMain();
            return;
        }

        setContentView(R.layout.activity_login);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        cbRemember = findViewById(R.id.cbRemember);
        btnLogin = findViewById(R.id.btnLogin);
        tvCreate = findViewById(R.id.tvCreate);

        // fill the saved email (Lab 8 - SharedPreferences)
        prefs = getSharedPreferences("settings", MODE_PRIVATE);
        String savedEmail = prefs.getString("email", "");
        if (!savedEmail.isEmpty()) {
            etEmail.setText(savedEmail);
            cbRemember.setChecked(true);
        }

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser();
            }
        });

        tvCreate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                createAccount();
            }
        });
    }

    private boolean inputIsValid() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (email.isEmpty()) {
            etEmail.setError("Email is required");
            return false;
        }
        if (password.length() < 6) {
            etPassword.setError("At least 6 characters");
            return false;
        }
        return true;
    }

    private void saveEmail(String email) {
        SharedPreferences.Editor editor = prefs.edit();
        if (cbRemember.isChecked()) {
            editor.putString("email", email);
        } else {
            editor.remove("email");
        }
        editor.apply();
    }

    private void loginUser() {
        if (!inputIsValid()) {
            return;
        }
        final String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    saveEmail(email);
                    goToMain();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(LoginActivity.this, "Login failed: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }

    private void createAccount() {
        if (!inputIsValid()) {
            return;
        }
        final String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        auth.createUserWithEmailAndPassword(email, password)
                .addOnSuccessListener(authResult -> {
                    saveEmail(email);
                    Toast.makeText(LoginActivity.this, "Account created", Toast.LENGTH_SHORT).show();
                    goToMain();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(LoginActivity.this, "Could not create account: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }

    private void goToMain() {
        startActivity(new Intent(LoginActivity.this, MainActivity.class));
        finish();
    }
}