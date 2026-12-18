package com.clarity.app;

/** Text for each OCD profile (subtype). Simple static helper methods. */
public class SubtypeInfo {
    public static final String CHECKING = "Checking";
    public static final String CONTAMINATION = "Contamination";
    public static final String OVERTHINKING = "Overthinking";

    public static final String INSIGHT_IMAGE_URL =
            "https://images.unsplash.com/photo-1506744038136-46273834b3fb?auto=format&fit=crop&w=800&q=60";

    public static String profileName(String subtype) {
        if (CHECKING.equals(subtype)) return "The Guardian";
        if (CONTAMINATION.equals(subtype)) return "The Protector";
        if (OVERTHINKING.equals(subtype)) return "The Overthinker";
        return "Not set yet";
    }

    public static String description(String subtype) {
        if (CHECKING.equals(subtype)) {
            return "You feel a strong sense of responsibility to prevent harm. Clarity gives you tools "
                    + "to build trust in your memory and to stop the checking loop.";
        }
        if (CONTAMINATION.equals(subtype)) {
            return "You care deeply about keeping yourself and others safe. Clarity gives you gentle "
                    + "exercises to face cleanliness worries step by step.";
        }
        if (OVERTHINKING.equals(subtype)) {
            return "Your mind works hard and replays things again and again. Clarity helps you notice "
                    + "thoughts without having to act on them.";
        }
        return "Take the short assessment so Clarity can personalise your tools.";
    }

    public static String insight(String subtype) {
        if (CHECKING.equals(subtype)) {
            return "Remember: checking once is enough. You can trust your memory.";
        }
        if (CONTAMINATION.equals(subtype)) {
            return "Remember: uncomfortable does not mean unsafe. The feeling will pass.";
        }
        if (OVERTHINKING.equals(subtype)) {
            return "Remember: thoughts are not actions. Having a thought does not make it true.";
        }
        return "Remember: small steps count. Be kind to yourself today.";
    }
}
