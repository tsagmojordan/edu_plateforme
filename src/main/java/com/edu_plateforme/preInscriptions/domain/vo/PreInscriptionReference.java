package com.edu_plateforme.preInscriptions.domain.vo;

import java.time.LocalDateTime;

public record PreInscriptionReference(String schoolName,String reference) {
    // private static String reference;
    public PreInscriptionReference {
        if (schoolName.isBlank()) {
            throw new IllegalArgumentException("School name can't be empty");
        }
        if (schoolName.length() > 255) {
            throw new IllegalArgumentException("School name can't be longer than 255 characters");
        }
        if (schoolName.length() < 2) {
            throw new IllegalArgumentException("School name can't be shorter than 2 characters");
        }
        reference= "EDU-" + schoolName.substring(0, 3).toUpperCase() + "-" + LocalDateTime.now().getNano();
    }
//
//    public String getReference() {
//        return reference;
//    }

}
