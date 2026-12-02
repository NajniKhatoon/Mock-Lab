package com.westminster.sports.controller;

import com.westminster.sports.model.Activity;
import com.westminster.sports.model.FitnessClass;
import com.westminster.sports.service.ActivityService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * TASK 4 — this file already exists. Add two endpoints.
 * All the imports you need are above.
 */
@RestController
@RequestMapping("/activities")
public class ActivityController {

    private final ActivityService service;

    /** PROVIDED — constructor injection. */
    public ActivityController(ActivityService service) {
        this.service = service;
    }

    /** PROVIDED — GET /activities returns every activity. */
    @GetMapping
    public List<Activity> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Activity getById(@RequestParam long id) {
        return service.getById(id);
    }

    // TODO 4a: GET /activities/{id} — return one activity from the service.
    //          No try/catch.

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Activity create(@RequestBody FitnessClass fitnessClass) {
        return service.add(fitnessClass);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // TODO 4b: POST /activities — take a FitnessClass from the request body
    //          and return the saved activity from the service.
    // TODO 4c: make it respond 201 Created.

}
