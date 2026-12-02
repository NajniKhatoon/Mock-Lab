package com.westminster.sports.repository;

import com.westminster.sports.model.Activity;
import com.westminster.sports.model.FitnessClass;
import com.westminster.sports.model.SwimSession;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** PROVIDED — your only edit is uncommenting the sample data after Task 2. */
@Repository
public class InMemoryActivityRepository implements ActivityRepository {

    private final Map<Long, Activity> store = new HashMap<>();
    private Long nextId = 1L;

    public InMemoryActivityRepository() {
        // AFTER TASK 2: uncomment the three lines below, and the two
        // imports at the top of this file. Then GET /activities shows 3 activities.
         save(new FitnessClass(null, "Spin", 45, "Maya Patel"));
         save(new SwimSession(null, "Early Lengths", 60, true));
         save(new SwimSession(null, "Family Splash", 45, false));
    }

    @Override
    public List<Activity> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public Optional<Activity> findById(Long id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public Activity save(Activity activity) {
        // Swagger's example body sends "id": 0 — treat that as "no id yet".
        if (activity.getId() == null || activity.getId() <= 0) {
            activity.setId(nextId++);
        }
        store.put(activity.getId(), activity);
        return activity;
    }

    @Override
    public void deleteById(Long id) {
        store.remove(id);
    }
}
