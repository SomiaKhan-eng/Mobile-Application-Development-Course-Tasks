package com.clarity.app;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.Button;

import androidx.core.content.ContextCompat;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/** Small helper for the 4 mood buttons and date formatting (used by several screens). */
public class MoodHelper {
    public static final String[] MOODS = {"Great", "Okay", "Low", "Anxious"};
    public static final String[] EMOJIS = {"😊", "🙂", "😔", "😰"};

    public static String emoji(String mood) {
        for (int i = 0; i < MOODS.length; i++) {
            if (MOODS[i].equals(mood)) return EMOJIS[i];
        }
        return "🙂";
    }

    /** Finds the 4 mood buttons inside layout_mood_row. */
    public static Button[] findButtons(View root) {
        return new Button[]{
                root.findViewById(R.id.btnMoodGreat),
                root.findViewById(R.id.btnMoodOkay),
                root.findViewById(R.id.btnMoodLow),
                root.findViewById(R.id.btnMoodAnxious)
        };
    }

    /** Colours the selected mood button green and the others grey. */
    public static void highlight(Context ctx, Button[] buttons, String selected) {
        for (int i = 0; i < buttons.length; i++) {
            int colorRes = MOODS[i].equals(selected) ? R.color.sage_dark : R.color.mood_idle;
            buttons[i].setBackgroundTintList(ColorStateList.valueOf(ContextCompat.getColor(ctx, colorRes)));
        }
    }

    public static String formatDate(long millis) {
        SimpleDateFormat f = new SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault());
        return f.format(new Date(millis));
    }
}
