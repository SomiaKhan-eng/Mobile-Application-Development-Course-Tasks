package com.example.uolinternshiptracker;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.snackbar.Snackbar;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    TextView tvEmpty, tvCount;
    ExtendedFloatingActionButton fabAdd;

    List<InternshipApplication> list = new ArrayList<>();
    ApplicationAdapter adapter;

    DatabaseReference ref;
    ValueEventListener listener;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        setTitle("UOL Internship Tracker");

        recyclerView = findViewById(R.id.recyclerView);
        tvEmpty = findViewById(R.id.tvEmpty);
        tvCount = findViewById(R.id.tvCount);
        fabAdd = findViewById(R.id.fabAdd);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            // nobody signed in
            startActivity(new Intent(this, LoginActivity.class));
            finish();
            return;
        }

        String uid = user.getUid();
        ref = FirebaseDatabase.getInstance().getReference("users")
                .child(uid).child("applications");

        adapter = new ApplicationAdapter(list, new ApplicationAdapter.OnItemListener() {
            @Override
            public void onItemClick(InternshipApplication app) {
                // UPDATE: open edit screen with the id
                Intent intent = new Intent(MainActivity.this, AddEditActivity.class);
                intent.putExtra("APP_ID", app.getId());
                startActivity(intent);
            }

            @Override
            public void onItemLongClick(InternshipApplication app) {
                showDeleteDialog(app);
            }
        });

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, AddEditActivity.class));
            }
        });

        readApplications();
    }

    // READ - live list
    private void readApplications() {
        listener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                list.clear();

                for (DataSnapshot child : snapshot.getChildren()) {
                    InternshipApplication app = child.getValue(InternshipApplication.class);
                    if (app != null) {
                        list.add(app);
                    }
                }

                // push keys are in time order, so reverse = newest first
                Collections.reverse(list);
                adapter.notifyDataSetChanged();

                tvCount.setText(list.size() + " applications");
                if (list.isEmpty()) {
                    tvEmpty.setVisibility(View.VISIBLE);
                } else {
                    tvEmpty.setVisibility(View.GONE);
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_LONG).show();
            }
        };

        ref.addValueEventListener(listener);
    }

    // DELETE
    private void showDeleteDialog(final InternshipApplication app) {
        new AlertDialog.Builder(this)
                .setTitle("Delete application?")
                .setMessage("Delete the application to " + app.getCompany() + "?")
                .setNegativeButton("Cancel", null)
                .setPositiveButton("Delete", (dialog, which) -> {
                    ref.child(app.getId()).removeValue();

                    Snackbar.make(recyclerView, "Application deleted", Snackbar.LENGTH_LONG)
                            .setAction("UNDO", v -> {
                                // put the same object back under the same id
                                ref.child(app.getId()).setValue(app);
                            })
                            .show();
                })
                .show();
    }

    // LOGOUT in the app bar
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.action_logout) {
            FirebaseAuth.getInstance().signOut();
            Intent intent = new Intent(this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (ref != null && listener != null) {
            ref.removeEventListener(listener);
        }
    }
}