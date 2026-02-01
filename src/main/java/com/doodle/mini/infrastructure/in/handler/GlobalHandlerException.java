package com.doodle.mini.infrastructure.in.handler;

import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.doodle.mini.domain.exceptions.FoundResourceException;
import com.doodle.mini.domain.exceptions.InvalidSlotException;
import com.doodle.mini.domain.exceptions.NotFoundResourceException;

@RestControllerAdvice
public class GlobalHandlerException extends ResponseEntityExceptionHandler {

    @ExceptionHandler(FoundResourceException.class)
    public ResponseEntity<ProblemDetail> handleFoundResourceException(FoundResourceException ex) {
        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    @ExceptionHandler(InvalidSlotException.class)
    public ResponseEntity<ProblemDetail> handleInvalidSlotException(InvalidSlotException ex) {
        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    @ExceptionHandler(NotFoundResourceException.class)
    public ResponseEntity<ProblemDetail> handleNotFoundResourceException(
            NotFoundResourceException ex) {
        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(HttpStatus.BAD_REQUEST, ex.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(problemDetail);
    }

    @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
    public ResponseEntity<ProblemDetail> handleObjectOptimisticLockingFailureException(
            ObjectOptimisticLockingFailureException ex) {
        ProblemDetail problemDetail =
                ProblemDetail.forStatusAndDetail(
                        HttpStatus.CONFLICT, "It was not possible to save it, retry it again");
        return ResponseEntity.status(HttpStatus.CONFLICT).body(problemDetail);
    }
}
