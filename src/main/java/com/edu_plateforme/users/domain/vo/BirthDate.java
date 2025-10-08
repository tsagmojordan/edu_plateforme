package com.edu_plateforme.users.domain.vo;

import java.util.Date;

public record BirthDate(int year, int month, int day) {

    public BirthDate{
        Date date = new Date();
        if(year<1900 || year>date.getYear()){
            throw new IllegalArgumentException("Non logical date submit "+date.getYear());
        }
        if(month<1 || month>12){
            throw new IllegalArgumentException("Non logical month submit "+month);
        }
        if(day<1 || day>31){
            throw new IllegalArgumentException("Non logical day submit "+day);
        }
        if(month==2 && day>29){
            throw new IllegalArgumentException("Non logical day submit "+day);
        }
        if(month==2 && day==29 && year%4!=0){
            throw new IllegalArgumentException("Non leap year "+year);
        }
        if(date.getYear() - year < 5){
            throw new IllegalArgumentException("The student must be at least 5 years old");
        }
    }
}
