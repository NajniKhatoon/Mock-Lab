package com.westminster.sports.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

/**
 * TASKS 3 and 5 — this file already exists. Complete it.
 * All the imports you need are above.
 */
// TODO 3c: make this class handle exceptions for every controller.
@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ActivityNotFoundException.class)

    // TODO 3d: make this method handle ActivityNotFoundException,
    //          and replace "return null" so it responds 404 Not Found
    //          with an ErrorResponse built from the exception's message.
    public ResponseEntity<ErrorResponse> handleNotFound(ActivityNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorResponse(ex.getMessage(),404));
    }

    @ExceptionHandler(InvalidActivityException.class)
    public ResponseEntity<ErrorResponse> handleInvalid(InvalidActivityException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(ex.getMessage(), 400));
    }

    // TODO 5c: write a SECOND handler method here, for
    //          InvalidActivityException, that responds 400 Bad Request
    //          with an ErrorResponse built from the exception's message.

}
