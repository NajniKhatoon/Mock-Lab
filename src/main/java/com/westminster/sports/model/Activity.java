package com.westminster.sports.model;

/**
 * PROVIDED — do not edit.
 *
 * The abstract parent. Every Activity has an id, a name and a
 * durationMinutes. Because it is abstract, you cannot create a plain
 * Activity — only one of its subclasses — and every subclass must
 * provide getSummary().
 */
public abstract class Activity {

    private Long id;
    private String name;
    private int durationMinutes;

    public Activity() {}

    public Activity(Long id, String name, int durationMinutes) {
        this.id = id;
        this.name = name;
        this.durationMinutes = durationMinutes;
    }

    public abstract String getSummary();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public int getDurationMinutes() { return durationMinutes; }
}
