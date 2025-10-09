package com.edu_plateforme.institution.domain.exceptions;



public class InstitutionNotFoundException extends RuntimeException{
    public InstitutionNotFoundException(String message) {
        super(message);
    }
}
