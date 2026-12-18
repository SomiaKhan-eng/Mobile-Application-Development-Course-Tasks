package com.clarity.app.models;

import java.util.ArrayList;

/** Provides the list of exercises (3 for each profile). */
public class ExerciseData {

    public static ArrayList<Exercise> getAll() {
        ArrayList<Exercise> list = new ArrayList<>();

        // ----- Checking -----
        list.add(new Exercise("The One-Check Rule", "Checking", "Easy", 10,
                "Check once, then walk away.",
                "After checking once, do NOT go back to check again for 10 minutes.",
                "1. Pick one everyday item, for example the door lock.\n"
                        + "2. Check it once, slowly, and say \"It is locked\".\n"
                        + "3. Walk away and do something else.\n"
                        + "4. If you feel the urge to check again, notice it and wait.\n"
                        + "5. Tap Begin and let the timer run."));
        list.add(new Exercise("Door Lock Delay", "Checking", "Medium", 15,
                "Lock the door without rechecking.",
                "Lock the door one time. Do not return to test the handle.",
                "1. Lock the door once.\n"
                        + "2. Do not pull or test the handle.\n"
                        + "3. Walk away and keep going with your day.\n"
                        + "4. Remind yourself: \"Uncertainty will pass.\""));
        list.add(new Exercise("Appliance Trust", "Checking", "Hard", 20,
                "Turn off a switch and leave the room.",
                "Switch it off once and trust your action.",
                "1. Turn off one appliance or switch.\n"
                        + "2. Say out loud what you did.\n"
                        + "3. Leave the room without looking back.\n"
                        + "4. Stay away until the timer ends."));

        // ----- Contamination -----
        list.add(new Exercise("Touch and Wait", "Contamination", "Easy", 10,
                "Touch a door handle and wait before washing.",
                "Do not wash your hands until the timer finishes.",
                "1. Touch a door handle or table.\n"
                        + "2. Notice how your body feels.\n"
                        + "3. Do not wash or wipe.\n"
                        + "4. Breathe slowly and wait."));
        list.add(new Exercise("Delayed Washing", "Contamination", "Medium", 15,
                "Wait longer before washing your hands.",
                "Wash only once, with normal soap and normal time.",
                "1. Touch a shared surface.\n"
                        + "2. Wait for the full timer.\n"
                        + "3. Wash once, for about 20 seconds.\n"
                        + "4. Dry your hands and stop."));
        list.add(new Exercise("Shared Surface Practice", "Contamination", "Hard", 20,
                "Touch shared surfaces and then touch your own things.",
                "Do not clean the surface or your hands afterwards.",
                "1. Touch a public surface, like a handrail.\n"
                        + "2. Touch your phone or bag.\n"
                        + "3. Do not clean anything.\n"
                        + "4. Stay with the feeling until it comes down."));

        // ----- Overthinking -----
        list.add(new Exercise("Thought Labeling", "Overthinking", "Easy", 10,
                "Name the thought instead of fighting it.",
                "Thoughts are not actions. Having a thought does not make it true.",
                "1. Sit comfortably and breathe.\n"
                        + "2. When a worry appears, say \"I am having the thought that...\".\n"
                        + "3. Do not argue with it or try to solve it.\n"
                        + "4. Return to your breathing."));
        list.add(new Exercise("Worry Postponement", "Overthinking", "Medium", 15,
                "Save your worries for a set time later.",
                "You may worry later. For now, come back to the present.",
                "1. Write the worry in one short line.\n"
                        + "2. Tell yourself: \"I will think about this at 8 pm.\"\n"
                        + "3. Go back to what you were doing.\n"
                        + "4. Repeat each time the worry returns."));
        list.add(new Exercise("Let It Float", "Overthinking", "Hard", 20,
                "Watch thoughts pass like clouds.",
                "Do not respond to the thought. Just watch it pass.",
                "1. Close your eyes or look at one spot.\n"
                        + "2. Imagine each thought as a cloud drifting by.\n"
                        + "3. Do not push it away or follow it.\n"
                        + "4. Keep watching until the timer ends."));
        return list;
    }
}
