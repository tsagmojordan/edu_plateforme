package com.edu_plateforme.users.domain.model;
import com.edu_plateforme.shared.*;
import com.edu_plateforme.users.domain.vo.*;

import java.io.Serializable;
import java.util.List;


public abstract class Users implements Serializable {

    protected UserId userId;
    protected Matricule matricule;
    protected String firstName;
    protected String lastName;
    protected List<PhoneNumber> phones;
    protected EmergencyContact emergencyContact;
    protected Email email;
    protected BirthDate birthDate;
    protected String placeOfBirthDay;
    protected Address address;
    protected String school;


    public Users() {
    }

    public Users(UserId userId, Matricule matricule, String firstName, String lastName, List<PhoneNumber> phones, EmergencyContact emergencyContact, Email email, BirthDate birthDate, String placeOfBirthDay, Address address, String school) {
        this.userId = userId;
        this.matricule = matricule;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phones = phones;
        this.emergencyContact = emergencyContact;
        this.email = email;
        this.birthDate = birthDate;
        this.placeOfBirthDay = placeOfBirthDay;
        this.address = address;
        this.school = school;
    }



    public EmergencyContact getEmergencyContact() {
        return emergencyContact;
    }

    public String getSchool() {
        return school;
    }

    public void setSchool(String school) {
    }

    public UserId getUserId() {
        return userId;
    }
    public Matricule getMatricule() {
        return matricule;
    }


    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public List<PhoneNumber> getPhones() {
        return phones;
    }

    public void setPhones(List<PhoneNumber> phones) {
        this.phones = phones;
    }

    public Email getEmail() {
        return email;
    }

    public BirthDate getDate() {
        return birthDate;
    }


    public String getPlaceOfBirthDay() {
        return placeOfBirthDay;
    }

    public void setPlaceOfBirthDay(String placeOfBirthDay) {
        this.placeOfBirthDay = placeOfBirthDay;
    }

    public Address getAddress() {
        return address;
    }

}
