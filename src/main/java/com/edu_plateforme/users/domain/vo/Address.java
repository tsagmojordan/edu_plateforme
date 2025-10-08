package com.edu_plateforme.users.domain.vo;

public record Address(String street, String city, String country) {
    public Address{
        if(street.isBlank() || city.isBlank() || country.isBlank()){
            throw new IllegalArgumentException("Address can't be empty");
        }
        if(street.length()>255 || city.length()>255 || country.length()>255){
            throw new IllegalArgumentException("Address can't be longer than 255 characters");
        }
        if(street.length()<2 || city.length()<2 || country.length()<2){
            throw new IllegalArgumentException("Address can't be shorter than 2 characters");
        }

    }
}
