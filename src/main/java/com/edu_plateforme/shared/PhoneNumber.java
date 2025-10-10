package com.edu_plateforme.shared;

public record PhoneNumber(String countryCode, Long number) {

//    public PhoneNumber{
////        if(countryCode.isBlank() ){
////            throw new IllegalArgumentException("Phone number can't be empty or invalid");
////        }
////        if(countryCode.length() > 5){
////            throw new IllegalArgumentException("Country code can't be less than 5 characters");
////        }
////        if(!countryCode().startsWith("+")){
////            throw new IllegalArgumentException("Country code must start with +");
////        }
////        if(number.toString().length()!=10){
////            throw new IllegalArgumentException("Phone number can't be less than 10 characters");
////        }
////    }
//
}
