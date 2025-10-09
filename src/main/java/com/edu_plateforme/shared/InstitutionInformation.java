package com.edu_plateforme.shared;

import java.util.List;

public record InstitutionInformation(
        String id,
        String institutionName,
        Address address,
        PhoneNumber phoneNumber,
        Email email,
        List<FieldOfStudyInformation> fieldOfStudyInformationList
) {
}
