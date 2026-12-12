package com.example.uolinternshiptracker;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class AddEditActivity extends AppCompatActivity {

    EditText etCompany, etRole, etDate, etNotes;
    Spinner spStatus;
    Button btnSave;

    String[] statuses = {"Applied", "Interview", "Offer", "Rejected"};

    DatabaseReference ref;
    String appId = null;   // null = add mode, not null = edit mode

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        etCompany = findViewById(R.id.etCompany);
        etRole = findViewById(R.id.etRole);
        etDate = findViewById(R.id.etDate);
        etNotes = findViewById(R.id.etNotes);
        spStatus = findViewById(R.id.spStatus);
        btnSave = findViewById(R.id.btnSave);

        setTitle("Add Application");
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        // spinner
        ArrayAdapter<String> spinnerAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_dropdown_item, statuses);
        spStatus.setAdapter(spinnerAdapter);

        // path: users/<uid>/applications
        String uid = FirebaseAuth.getInstance().getCurrentUser().getUid();
        ref = FirebaseDatabase.getInstance().getReference("users")
                .child(uid).child("applications");

        // date picker
        etDate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePicker();
            }
        });

        // is this edit mode?
        appId = getIntent().getStringExtra("APP_ID");
        if (appId != null) {
            setTitle("Edit Application");
            loadApplication();
        } else {
            // add mode: put today's date by default
            Calendar c = Calendar.getInstance();
            etDate.setText(makeDate(c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)));
        }

        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (appId == null) {
                    createApplication();
                } else {
                    updateApplication();
                }
            }
        });
    }

    private String makeDate(int year, int month, int day) {
        // month starts from 0, so add 1
        return String.format("%04d-%02d-%02d", year, month + 1, day);
    }

    private void showDatePicker() {
        Calendar c = Calendar.getInstance();
        DatePickerDialog dialog = new DatePickerDialog(this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int day) {
                        etDate.setText(makeDate(year, month, day));
                    }
                },
                c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH));
        dialog.show();
    }

    // EDIT MODE: read the record from Firebase and fill the fields
    private void loadApplication() {
        ref.child(appId).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                InternshipApplication app = snapshot.getValue(InternshipApplication.class);
                if (app == null) {
                    return;
                }
                etCompany.setText(app.getCompany());
                etRole.setText(app.getRole());
                etDate.setText(app.getAppliedOn());
                etNotes.setText(app.getNotes());

                for (int i = 0; i < statuses.length; i++) {
                    if (statuses[i].equals(app.getStatus())) {
                        spStatus.setSelection(i);
                    }
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(AddEditActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
            }
        });
    }
    private boolean inputIsValid() {
        if (etCompany.getText().toString().trim().isEmpty()) {
            etCompany.setError("Company is required");
            etCompany.requestFocus();
            Toast.makeText(this, "Please enter the company", Toast.LENGTH_SHORT).show();
            return false;
        }
        if (etRole.getText().toString().trim().isEmpty()) {
            etRole.setError("Role is required");
            etRole.requestFocus();
            Toast.makeText(this, "Please enter the role", Toast.LENGTH_SHORT).show();
            return false;
        }
        return true;
    }

    // CREATE
    private void createApplication() {
        if (!inputIsValid()) {
            return;
        }

        String company = etCompany.getText().toString().trim();
        String role = etRole.getText().toString().trim();
        String status = spStatus.getSelectedItem().toString();
        String date = etDate.getText().toString();
        String notes = etNotes.getText().toString().trim();

        String id = ref.push().getKey();
        InternshipApplication app = new InternshipApplication(id, company, role, status, date, notes);

        ref.child(id).setValue(app)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(AddEditActivity.this, "Application saved", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(AddEditActivity.this, "Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }

    // UPDATE - only the edited fields, never push()
    private void updateApplication() {
        if (!inputIsValid()) {
            return;
        }

        Map<String, Object> map = new HashMap<>();
        map.put("company", etCompany.getText().toString().trim());
        map.put("role", etRole.getText().toString().trim());
        map.put("status", spStatus.getSelectedItem().toString());
        map.put("appliedOn", etDate.getText().toString());
        map.put("notes", etNotes.getText().toString().trim());

        ref.child(appId).updateChildren(map)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(AddEditActivity.this, "Application updated", Toast.LENGTH_SHORT).show();
                    finish();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(AddEditActivity.this, "Error: " + e.getMessage(),
                                Toast.LENGTH_LONG).show());
    }

    // back arrow in the app bar
    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}