package com.westminster.sports.model;

/**
 * TASK 1 — this file already exists. Complete it.
 *
 * A FitnessClass is a kind of Activity with one extra piece of data:
 * the instructor who leads it. Its summary should read like:
 *     Class: Spin with Maya Patel (45 min)
 */
public class FitnessClass extends Activity {

    // TODO 1a: add a private String field called instructor,
    //          and a public getter called getInstructor().
    private String instructor;
    public FitnessClass() {
        super();
    }
    public String getInstructor(){
        return instructor;
    }

    // TODO 1b: add a constructor taking
    //          (Long id, String name, int durationMinutes, String instructor).
    //          Pass the first three to super(...), then set instructor.

    /** PROVIDED — needed so JSON can be turned into a FitnessClass. */
    public FitnessClass(Long id, String name, int durationMinutes, String instructor) {
        super(id,name,durationMinutes);
        this.instructor = instructor;
    }

    // TODO 1c: replace "TODO" with a summary that includes the instructor.
    @Override
    public String getSummary() {
        return "Class: " + getName() + " with " + instructor + " (" + getDurationMinutes() + " min)";
    }
}
