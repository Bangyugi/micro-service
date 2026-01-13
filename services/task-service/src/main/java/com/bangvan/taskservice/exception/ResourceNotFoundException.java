package com.bangvan.taskservice.exception;

public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }

    public ResourceNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ResourceNotFoundException(String resouce, String field, String value) {
        super(String.format("%s not found with %s: %s", resouce,field,value));
    }


    
}
