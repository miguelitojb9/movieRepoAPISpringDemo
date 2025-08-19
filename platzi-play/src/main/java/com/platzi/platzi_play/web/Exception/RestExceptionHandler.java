package com.platzi.platzi_play.web.Exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.platzi.platzi_play.domain.exception.MovieAlreadyExist;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(MovieAlreadyExist.class)
    public ResponseEntity<Error> handleException(MovieAlreadyExist e){
        Error error = new Error("MovieAlreadyExists", e.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    

}
