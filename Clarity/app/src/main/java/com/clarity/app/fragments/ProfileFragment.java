package com.clarity.app.fragments;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;

import com.clarity.app.LoginActivity;
import com.clarity.app.Prefs;
import com.clarity.app.QuizActivity;
import com.clarity.app.R;
import com.clarity.app.SubtypeInfo;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.SetOptions;

import java.util.HashMap;
import java.util.Map;

/** Lab 6 + 8 + 11 fragment: profile, preferences (SharedPreferences) and logout. */
public class ProfileFragment extends Fragment {

    private SharedPreferences prefs;
    private TextView tvAvatar, tvName;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);
        prefs = requireActivity().getSharedPreferences(Prefs.FILE, 0);

        tvAvatar = view.findViewById(R.id.tvAvatar);
        tvName = view.findViewById(R.id.tvName);
        TextView tvEmail = view.findViewById(R.id.tvEmail);
        TextView tvSubtype = view.findViewById(R.id.tvSubtype);
        TextView tvCountry = view.findViewById(R.id.tvCountry);
        CheckBox cbRemember = view.findViewById(R.id.cbRemember);
        CheckBox cbInsight = view.findViewById(R.id.cbInsight);
        EditText etNewName = view.findViewById(R.id.etNewName);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        tvEmail.setText(user != null ? user.getEmail() : "");
        showName(prefs.getString(Prefs.KEY_NAME, ""));

        String subtype = prefs.getString(Prefs.KEY_SUBTYPE, "");
        tvSubtype.setText("Profile: " + SubtypeInfo.profileName(subtype));
        String country = prefs.getString(Prefs.KEY_COUNTRY, "");
        tvCountry.setText("Country: " + (country.isEmpty() ? "-" : country));

        // Preferences saved in SharedPreferences (Lab 8)
        cbRemember.setChecked(prefs.getBoolean(Prefs.KEY_REMEMBER, true));
        cbInsight.setChecked(prefs.getBoolean(Prefs.KEY_SHOW_INSIGHT, true));
        cbRemember.setOnCheckedChangeListener((b, checked) -> {
            prefs.edit().putBoolean(Prefs.KEY_REMEMBER, checked).apply();
            Toast.makeText(getContext(), "Preference saved", Toast.LENGTH_SHORT).show();
        });
        cbInsight.setOnCheckedChangeListener((b, checked) -> {
            prefs.edit().putBoolean(Prefs.KEY_SHOW_INSIGHT, checked).apply();
            Toast.makeText(getContext(), "Preference saved", Toast.LENGTH_SHORT).show();
        });

        // UPDATE the user profile in Firestore
        view.findViewById(R.id.btnUpdateName).setOnClickListener(v -> {
            String newName = etNewName.getText().toString().trim();
            if (newName.isEmpty()) {
                etNewName.setError("Enter a name");
                return;
            }
            updateName(newName);
            etNewName.setText("");
        });

        view.findViewById(R.id.btnRetake).setOnClickListener(v ->
                startActivity(new Intent(getActivity(), QuizActivity.class)));

        view.findViewById(R.id.btnLogout).setOnClickListener(v -> confirmLogout());

        return view;
    }

    private void showName(String name) {
        tvName.setText(name.isEmpty() ? "Clarity user" : name);
        tvAvatar.setText(name.isEmpty() ? "C" : name.substring(0, 1).toUpperCase());
    }

    private void updateName(String newName) {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) return;

        Map<String, Object> data = new HashMap<>();
        data.put("name", newName);
        FirebaseFirestore.getInstance().collection("users").document(user.getUid())
                .set(data, SetOptions.merge())
                .addOnSuccessListener(unused -> {
                    prefs.edit().putString(Prefs.KEY_NAME, newName).apply();
                    showName(newName);
                    Toast.makeText(getContext(), "Name updated", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e ->
                        Toast.makeText(getContext(), "Could not update name", Toast.LENGTH_SHORT).show());
    }

    private void confirmLogout() {
        new AlertDialog.Builder(requireContext())
                .setTitle("Log out?")
                .setMessage("You will need to log in again.")
                .setPositiveButton("Log out", (dialog, which) -> {
                    FirebaseAuth.getInstance().signOut();
                    prefs.edit().clear().apply();
                    Toast.makeText(getContext(), "Logged out", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(getActivity(), LoginActivity.class);
                    intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
