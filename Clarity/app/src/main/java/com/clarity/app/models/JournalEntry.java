package com.clarity.app.models;

import com.google.firebase.firestore.DocumentSnapshot;

/** Main CRUD entity: one journal entry stored in Firestore (Lab 12). */
public class JournalEntry {
    private String id;
    private String title;
    private String content;
    private String mood;
    private int suds;      // distress level 0 - 10
    private long date;     // time in milliseconds

    public JournalEntry() { }

    public JournalEntry(String id, String title, String content, String mood, int suds, long date) {
        this.id = id;
        this.title = title;
        this.content = content;
        this.mood = mood;
        this.suds = suds;
        this.date = date;
    }

    /** Builds an entry from a Firestore document. */
    public static JournalEntry fromDoc(DocumentSnapshot d) {
        JournalEntry e = new JournalEntry();
        e.id = d.getId();
        e.title = d.getString("title") == null ? "" : d.getString("title");
        e.content = d.getString("content") == null ? "" : d.getString("content");
        e.mood = d.getString("mood") == null ? "" : d.getString("mood");
        Long s = d.getLong("suds");
        e.suds = (s == null) ? 0 : s.intValue();
        Long dt = d.getLong("date");
        e.date = (dt == null) ? 0 : dt;
        return e;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }
    public String getMood() { return mood; }
    public void setMood(String mood) { this.mood = mood; }
    public int getSuds() { return suds; }
    public void setSuds(int suds) { this.suds = suds; }
    public long getDate() { return date; }
    public void setDate(long date) { this.date = date; }
}
