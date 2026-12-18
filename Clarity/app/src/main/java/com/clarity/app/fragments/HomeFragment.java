package com.clarity.app.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.cardview.widget.CardView;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.clarity.app.MoodHelper;
import com.clarity.app.Prefs;
import com.clarity.app.R;
import com.clarity.app.SosActivity;
import com.clarity.app.SubtypeInfo;
import com.clarity.app.adapters.CheckInAdapter;
import com.clarity.app.models.CheckIn;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;

/** Lab 6 fragment. Daily check-in saved in Firebase Realtime Database (Lab 9). */
public class HomeFragment extends Fragment {

    private String selectedMood = "";
    private Button[] moodButtons;
    private EditText etNote;
    private TextView tvNoCheckIns, tvInsight;
    private CardView cardInsight;
    private ImageView ivInsight;

    private final ArrayList<CheckIn> checkIns = new ArrayList<>();
    private CheckInAdapter adapter;

    private DatabaseReference checkInsRef;
    private Query recentQuery;
    private ValueEventListener listener;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        SharedPreferences prefs = requireActivity().getSharedPreferences(Prefs.FILE, 0);
        String name = prefs.getString(Prefs.KEY_NAME, "");
        TextView tvGreeting = view.findViewById(R.id.tvGreeting);
        tvGreeting.setText(name.isEmpty() ? "Hi there" : "Hi, " + name);

        // Mood buttons
        moodButtons = MoodHelper.findButtons(view);
        MoodHelper.highlight(requireContext(), moodButtons, selectedMood);
        for (int i = 0; i < moodButtons.length; i++) {
            final String mood = MoodHelper.MOODS[i];
            moodButtons[i].setOnClickListener(v -> {
                selectedMood = mood;
                MoodHelper.highlight(requireContext(), moodButtons, selectedMood);
            });
        }

        etNote = view.findViewById(R.id.etNote);
        tvNoCheckIns = view.findViewById(R.id.tvNoCheckIns);
        tvInsight = view.findViewById(R.id.tvInsight);
        cardInsight = view.findViewById(R.id.cardInsight);
        ivInsight = view.findViewById(R.id.ivInsight);

        // RecyclerView for recent check-ins
        RecyclerView rv = view.findViewById(R.id.rvCheckIns);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new CheckInAdapter(checkIns);
        rv.setAdapter(adapter);

        // Firebase Realtime Database reference: checkins / <userId>
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        String uid = (user != null) ? user.getUid() : "guest";
        checkInsRef = FirebaseDatabase.getInstance().getReference("checkins").child(uid);
        recentQuery = checkInsRef.limitToLast(5);

        view.findViewById(R.id.btnSaveCheckIn).setOnClickListener(v -> saveCheckIn());
        view.findViewById(R.id.btnSos).setOnClickListener(v ->
                startActivity(new Intent(getActivity(), SosActivity.class)));

        return view;
    }

    private void saveCheckIn() {
        if (selectedMood.isEmpty()) {
            Toast.makeText(getContext(), "Please choose how you feel first", Toast.LENGTH_SHORT).show();
            return;
        }
        String note = etNote.getText().toString().trim();
        CheckIn checkIn = new CheckIn(selectedMood, note, System.currentTimeMillis());

        String key = checkInsRef.push().getKey();
        if (key == null) return;
        checkInsRef.child(key).setValue(checkIn)
                .addOnSuccessListener(unused -> {
                    Toast.makeText(getContext(), "Check-in saved", Toast.LENGTH_SHORT).show();
                    etNote.setText("");
                    selectedMood = "";
                    MoodHelper.highlight(requireContext(), moodButtons, selectedMood);
                })
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), "Could not save check-in", Toast.LENGTH_SHORT).show());
    }

    @Override
    public void onStart() {
        super.onStart();

        // Show or hide the insight card (setting saved in SharedPreferences)
        SharedPreferences prefs = requireActivity().getSharedPreferences(Prefs.FILE, 0);
        if (prefs.getBoolean(Prefs.KEY_SHOW_INSIGHT, true)) {
            cardInsight.setVisibility(View.VISIBLE);
            tvInsight.setText(SubtypeInfo.insight(prefs.getString(Prefs.KEY_SUBTYPE, "")));
            // Lab 4: load an online image with Glide
            Glide.with(this)
                    .load(SubtypeInfo.INSIGHT_IMAGE_URL)
                    .placeholder(R.drawable.logo_clarity)
                    .error(R.drawable.logo_clarity)
                    .into(ivInsight);
        } else {
            cardInsight.setVisibility(View.GONE);
        }

        // Live updates from the Realtime Database
        listener = new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                checkIns.clear();
                for (DataSnapshot s : snapshot.getChildren()) {
                    CheckIn c = s.getValue(CheckIn.class);
                    if (c != null) checkIns.add(c);
                }
                Collections.reverse(checkIns);   // newest first
                adapter.notifyDataSetChanged();
                tvNoCheckIns.setVisibility(checkIns.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                if (isAdded()) {
                    Toast.makeText(getContext(), "Could not load check-ins", Toast.LENGTH_SHORT).show();
                }
            }
        };
        recentQuery.addValueEventListener(listener);
    }

    @Override
    public void onStop() {
        super.onStop();
        if (listener != null) {
            recentQuery.removeEventListener(listener);   // stop listening when screen is hidden
        }
    }
}
