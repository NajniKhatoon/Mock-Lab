package com.westminster.sports.exception;

/**
 * TASK 3 (part 1) — this file already exists. Complete it.
 *
 * Thrown when a requested activity does not exist.
 */
public class ActivityNotFoundException extends RuntimeException{
    public ActivityNotFoundException(Long id) {
        super("Activity not found with id: " + id);
    }

    // TODO 3a: make this class extend RuntimeException.
    //          Add a constructor that takes a Long id and calls
    //          super(...) with a message that includes the id.

}
