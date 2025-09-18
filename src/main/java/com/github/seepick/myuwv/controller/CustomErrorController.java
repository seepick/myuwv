package com.github.seepick.myuwv.controller;

import com.github.seepick.myuwv.service.PersonInvalidException;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.java.Log;
import lombok.val;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.NoSuchElementException;

// https://www.baeldung.com/spring-boot-custom-error-page
// https://www.geeksforgeeks.org/advance-java/spring-boot-custom-error-pages/
@Log
@ControllerAdvice
public class CustomErrorController extends ResponseEntityExceptionHandler {

    @ExceptionHandler({Exception.class}) // TODO doesn't work?!?
    public ResponseEntity<Object> handleAllExceptions(Exception exception) {
//        val status = request.getAttribute(RequestDispatcher.ERROR_STATUS_CODE);
//        log.warning(String.format("Error: %s on %s %s", status,
//                request.getMethod(), request.getRequestURI()));
        CustomErrorResponse error = new CustomErrorResponse("Server Error", exception.getLocalizedMessage());
        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler({PersonInvalidException.class})
    public ResponseEntity<Object> handlePersonInvalidExceptions(PersonInvalidException exception) {
        CustomErrorResponse error = new CustomErrorResponse("Person Invalid", exception.getLocalizedMessage());
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }
}

record CustomErrorResponse(String error, String message) {
}

