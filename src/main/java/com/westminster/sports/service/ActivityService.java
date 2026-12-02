package com.westminster.sports.service;

import com.westminster.sports.exception.ActivityNotFoundException;
import com.westminster.sports.exception.InvalidActivityException;
import com.westminster.sports.model.Activity;
import com.westminster.sports.repository.ActivityRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * PROVIDED, except one TODO in getById() (Task 3) and one in add() (Task 5).
 */
@Service
public class ActivityService {

    private final ActivityRepository repository;

    /** PROVIDED — Spring passes the repository in (constructor injection). */
    public ActivityService(ActivityRepository repository) {
        this.repository = repository;
    }

    /** PROVIDED. */
    public List<Activity> getAll() {
        return repository.findAll();
    }

    public Activity getById(Long id) {
        // TODO 3b: when there is no activity with this id, throw a new
        //          ActivityNotFoundException(id) instead of returning null.
        return repository.findById(id)
                .orElseThrow(() -> new ActivityNotFoundException(id));
    }

    public Activity add(Activity activity) {
        if (activity.getDurationMinutes() <= 0) {
            throw new InvalidActivityException(
                    "Duration must be greater than 0 minutes, but was "
                            + activity.getDurationMinutes());
        }
        // TODO 5b: an activity must last more than 0 minutes. If its
        //          durationMinutes is 0 or less, throw a new
        //          InvalidActivityException with a helpful message,
        //          BEFORE anything is saved.
        //          (Uncomment the import at the top once the class exists.)

        return repository.save(activity);
    }
    public void delete(Long id) {
        getById(id);
        repository.deleteById(id);
    }
}
