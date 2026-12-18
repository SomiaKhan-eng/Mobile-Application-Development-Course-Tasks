package com.clarity.app.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.clarity.app.ExerciseDetailActivity;
import com.clarity.app.Prefs;
import com.clarity.app.R;
import com.clarity.app.SubtypeInfo;
import com.clarity.app.adapters.ExerciseAdapter;
import com.clarity.app.models.Exercise;
import com.clarity.app.models.ExerciseData;

import java.util.ArrayList;

/** Lab 6 + 7 fragment: exercise list, filtered by the user's profile. */
public class ToolsFragment extends Fragment {

    private final ArrayList<Exercise> allExercises = ExerciseData.getAll();
    private final ArrayList<Exercise> shown = new ArrayList<>();
    private ExerciseAdapter adapter;
    private boolean showAll = false;
    private String subtype = "";
    private TextView tvSub;
    private Button btnToggle;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_tools, container, false);

        SharedPreferences prefs = requireActivity().getSharedPreferences(Prefs.FILE, 0);
        subtype = prefs.getString(Prefs.KEY_SUBTYPE, "");

        tvSub = view.findViewById(R.id.tvToolsSub);
        btnToggle = view.findViewById(R.id.btnToggleAll);

        RecyclerView rv = view.findViewById(R.id.rvExercises);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new ExerciseAdapter(shown, this::openExercise);
        rv.setAdapter(adapter);

        btnToggle.setOnClickListener(v -> {
            showAll = !showAll;
            refreshList();
        });

        refreshList();
        return view;
    }

    /** Filter: show only the exercises for the user's profile, or all of them. */
    private void refreshList() {
        shown.clear();
        boolean noProfile = subtype.isEmpty();
        for (Exercise e : allExercises) {
            if (showAll || noProfile || e.getSubtype().equals(subtype)) {
                shown.add(e);
            }
        }
        adapter.notifyDataSetChanged();

        if (showAll || noProfile) {
            tvSub.setText("All exercises");
        } else {
            tvSub.setText("For you: " + SubtypeInfo.profileName(subtype));
        }
        btnToggle.setText(showAll ? "Show only my exercises" : "Show all exercises");
        btnToggle.setVisibility(noProfile ? View.GONE : View.VISIBLE);
    }

    private void openExercise(Exercise e) {
        Intent intent = new Intent(getActivity(), ExerciseDetailActivity.class);
        intent.putExtra("title", e.getTitle());
        intent.putExtra("difficulty", e.getDifficulty());
        intent.putExtra("minutes", e.getMinutes());
        intent.putExtra("subtype", e.getSubtype());
        intent.putExtra("rule", e.getRule());
        intent.putExtra("steps", e.getSteps());
        startActivity(intent);
    }
}
