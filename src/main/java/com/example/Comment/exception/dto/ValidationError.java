package com.example.Comment.exception.dto;

import java.util.ArrayList;
import java.util.List;

public class ValidationError{
    public final int status;
    private List<FieldError> fieldErrors = new ArrayList<>();

    public ValidationError(int status, List<FieldError> fieldErrors){
        this.status = status;
        this.fieldErrors = fieldErrors;
    }

    public int getStatus( ){
        return status;
    }

    public List<FieldError> getFieldErrors( ){
        return fieldErrors;
    }
}
