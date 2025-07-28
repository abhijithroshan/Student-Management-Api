package com.project.crud.ems_backend.exception;

public class ResourceNotFoundException extends  RuntimeException {
    public ResourceNotFoundException(String message)
    {
        super(message);
    }

}