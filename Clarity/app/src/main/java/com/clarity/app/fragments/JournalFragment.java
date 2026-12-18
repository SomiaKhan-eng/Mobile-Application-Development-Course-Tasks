package com.clarity.app.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.clarity.app.AddEditJournalActivity;
import com.clarity.app.JournalDetailActivity;
import com.clarity.app.R;
import com.clarity.app.adapters.JournalAdapter;
import com.clarity.app.models.JournalEntry;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.ArrayList;
import java.util.Collections;

/** Lab 6 + 7 + 10 + 12: list of journal entries (READ) with live updates and search. */
public class JournalFragment extends Fragment {

    private final ArrayList<JournalEntry> allEntries = new ArrayList<>();   // everything from Firestore
    private final ArrayList<JournalEntry> shownEntries = new ArrayList<>(); // after search filter

    private JournalAdapter adapter;
    private EditText etSearch;
    private TextView tvEmpty;
    private ProgressBar progress;
    private ListenerRegistration registration;
    private String uid = "";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_journal, container, false);

        etSearch = view.findViewById(R.id.etSearch);
        tvEmpty = view.findViewById(R.id.tvEmpty);
        progress = view.findViewById(R.id.progressJournal);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) uid = user.getUid();

        RecyclerView rv = view.findViewById(R.id.rvJournal);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new JournalAdapter(shownEntries, this::openDetail);
        rv.setAdapter(adapter);

        // CREATE: open the empty form
        view.findViewById(R.id.btnNewEntry).setOnClickListener(v ->
                startActivity(new Intent(getActivity(), AddEditJournalActivity.class)));

        // Search button: filters the list by title or content
        view.findViewById(R.id.btnSearch).setOnClickListener(v -> applyFilter());

        return view;
    }

    /** Lab 8: send the selected record to the detail screen with Intent extras. */
    private void openDetail(JournalEntry e) {
        Intent intent = new Intent(getActivity(), JournalDetailActivity.class);
        intent.putExtra("id", e.getId());
        intent.putExtra("title", e.getTitle());
        intent.putExtra("content", e.getContent());
        intent.putExtra("mood", e.getMood());
        intent.putExtra("suds", e.getSuds());
        intent.putExtra("date", e.getDate());
        startActivity(intent);
    }

    @Override
    public void onStart() {
        super.onStart();
        // Lab 10: addSnapshotListener gives live updates (list refreshes after add / edit / delete)
        registration = FirebaseFirestore.getInstance().collection("journals")
                .whereEqualTo("uid", uid)
                .addSnapshotListener((snapshot, error) -> {
                    if (!isAdded()) return;
                    progress.setVisibility(View.GONE);
                    if (error != null || snapshot == null) {
                        Toast.makeText(getContext(), "Could not load entries", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    allEntries.clear();
                    for (DocumentSnapshot d : snapshot.getDocuments()) {
                        allEntries.add(JournalEntry.fromDoc(d));
                    }
                    // Sort: newest first
                    Collections.sort(allEntries, (a, b) -> Long.compare(b.getDate(), a.getDate()));
                    applyFilter();
                });
    }

    @Override
    public void onStop() {
        super.onStop();
        if (registration != null) registration.remove();   // stop listening
    }

    /** Search / filter: keep entries whose title or content contains the typed text. */
    private void applyFilter() {
        String q = etSearch.getText().toString().trim().toLowerCase();
        shownEntries.clear();
        for (JournalEntry e : allEntries) {
            if (q.isEmpty()
                    || e.getTitle().toLowerCase().contains(q)
                    || e.getContent().toLowerCase().contains(q)) {
                shownEntries.add(e);
            }
        }
        adapter.notifyDataSetChanged();

        if (allEntries.isEmpty()) {
            tvEmpty.setText("No journal entries yet.\nTap + New entry to write your first one.");
            tvEmpty.setVisibility(View.VISIBLE);
        } else if (shownEntries.isEmpty()) {
            tvEmpty.setText("No entries match your search.");
            tvEmpty.setVisibility(View.VISIBLE);
        } else {
            tvEmpty.setVisibility(View.GONE);
        }
    }
}
