package com.clarity.app;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

/** Support screen: a long ScrollView with calming steps and helpline numbers (all text is in the layout). */
public class SosActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sos);
        findViewById(R.id.btnBackSos).setOnClickListener(v -> finish());
    }
}
