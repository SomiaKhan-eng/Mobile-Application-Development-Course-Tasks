package com.clarity.app.models;

/** Daily check-in saved in Firebase Realtime Database (Lab 9). */
public class CheckIn {
    private String mood;
    private String note;
    private long timestamp;

    // Empty constructor is required by Firebase
    public CheckIn() { }

    public CheckIn(String mood, String note, long timestamp) {
        this.mood = mood;
        this.note = note;
        this.timestamp = timestamp;
    }

    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    public long getTimestamp() { return timestamp; }
    public void setTimestamp(long timestamp) { this.timestamp = timestamp; }
}
