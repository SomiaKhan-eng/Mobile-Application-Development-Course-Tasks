package com.clarity.app.models;

/** One exposure exercise (kept in a local ArrayList, Lab 1-2). */
public class Exercise {
    private String title;
    private String subtype;
    private String difficulty;
    private int minutes;
    private String description;
    private String rule;
    private String steps;

    public Exercise(String title, String subtype, String difficulty, int minutes,
                    String description, String rule, String steps) {
        this.title = title;
        this.subtype = subtype;
        this.difficulty = difficulty;
        this.minutes = minutes;
        this.description = description;
        this.rule = rule;
        this.steps = steps;
    }

    public String getTitle() { return title; }
    public String getSubtype() { return subtype; }
    public String getDifficulty() { return difficulty; }
    public int getMinutes() { return minutes; }
    public String getDescription() { return description; }
    public String getRule() { return rule; }
    public String getSteps() { return steps; }
}
