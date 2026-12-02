package com.westminster.sports.repository;

import com.westminster.sports.model.Activity;

import java.util.List;
import java.util.Optional;

/** PROVIDED — do not edit. The data-access contract. */
public interface ActivityRepository {

    List<Activity> findAll();

    Optional<Activity> findById(Long id);

    /** Assigns a new id if the activity does not have one yet, then stores it. */
    Activity save(Activity activity);

    /** Removes the activity with this id, if there is one. */
    void deleteById(Long id);
}
