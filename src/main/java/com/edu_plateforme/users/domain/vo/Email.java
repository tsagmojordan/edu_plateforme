package com.edu_plateforme.users.domain.vo;

public record Email(String firstName,String lastName) {

    public Email{

    }
    String generateEmail(String firstName, String matricule){
        return firstName+"."+matricule+"@"+"edukamer-uv.com";
    }
}
