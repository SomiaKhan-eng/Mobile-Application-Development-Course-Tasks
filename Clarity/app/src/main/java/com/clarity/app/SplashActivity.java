package com.clarity.app;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

/** Lab 5: Splash screen with fade animation and a Handler delay. */
public class SplashActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // Fade-in animation on the logo
        ImageView logo = findViewById(R.id.ivLogo);
        logo.startAnimation(AnimationUtils.loadAnimation(this, R.anim.fade_in));

        // Wait 2.5 seconds, then open the next screen
        new Handler(Looper.getMainLooper()).postDelayed(this::openNextScreen, 2500);
    }

    private void openNextScreen() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        SharedPreferences prefs = getSharedPreferences(Prefs.FILE, MODE_PRIVATE);
        boolean remember = prefs.getBoolean(Prefs.KEY_REMEMBER, true);

        Intent intent;
        if (user != null && remember) {
            intent = new Intent(this, MainActivity.class);   // already logged in
        } else {
            if (user != null) {
                FirebaseAuth.getInstance().signOut();         // user did not want to stay logged in
            }
            intent = new Intent(this, LoginActivity.class);
        }
        startActivity(intent);
        finish();
    }
}
