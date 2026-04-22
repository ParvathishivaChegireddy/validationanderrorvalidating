package com.spantag;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

	// Controller + Exception Handling in one file
@RestController
public class UserController {
	    
	    @PostMapping("/user")
	    public ResponseEntity<String> createUser(@Valid @RequestBody UserDto user){
	        return ResponseEntity.ok("User created successfully");
	    }

	    // Exception Handler (RFC 7807 style)
	    @ExceptionHandler(MethodArgumentNotValidException.class)
	    public ResponseEntity<Map<String, Object>> handleValidation(MethodArgumentNotValidException ex) {

	        Map<String, String> errors = new HashMap<>();
	        ex.getBindingResult().getFieldErrors().forEach(error ->
	                errors.put(error.getField(), error.getDefaultMessage())
	        );

	        Map<String, Object> response = new HashMap<>();
	        response.put("type", "validation-error");
	        response.put("title", "Validation Failed");
	        response.put("status", 400);
	        response.put("detail", "Invalid input");
	        response.put("errors", errors);

	        return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	    }
}


