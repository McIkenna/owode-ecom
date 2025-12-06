package com.owode.ecommerceproject.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ExceptionHandlerMapping {
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public ResponseEntity<?> ExceptionMappingService(BindingResult result){
        if(result.hasErrors()){
            Map<String, String> mappedErrors = new HashMap<>();
            result.getFieldErrors().forEach(error -> {
                mappedErrors.put(error.getField(), error.getDefaultMessage());
            });
            return new ResponseEntity<Map<String, String>>(mappedErrors, HttpStatus.BAD_REQUEST);
        }
        return null;
    }
}
