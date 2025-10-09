package com.edu_plateforme.users.domain.model;

import com.edu_plateforme.shared.*;
import com.edu_plateforme.users.domain.vo.*;
import java.util.List;


public class Student extends Users {
    private String fieldOfStudyId;
    private Level level;
    private String noteBookId;

    public Student() {
        super();
    }

    public Student(UserId userId, Matricule matricule, String firstName, String lastName, List<PhoneNumber> phones, EmergencyContact emergencyContact, Email email, BirthDate birthDate, String placeOfBirthDay, Address address, String school, String fieldOfStudyId, Level level, String noteBookId) {
        super(userId, matricule, firstName, lastName, phones, emergencyContact, email, birthDate, placeOfBirthDay, address, school);
        this.fieldOfStudyId = fieldOfStudyId;
        this.level = level;
        this.noteBookId = noteBookId;
    }

    public String getFieldOfStudyId() {
        return fieldOfStudyId;
    }

    public void setFieldOfStudyId(String fieldOfStudyId) {
        this.fieldOfStudyId = fieldOfStudyId;
    }

    public Level getLevel() {
        return level;
    }


    public String getNoteBookId() {
        return noteBookId;
    }


}
