package com.edu_plateforme.users.application.command;

import com.edu_plateforme.users.domain.vo.Address;
import com.edu_plateforme.users.domain.vo.BirthDate;
import com.edu_plateforme.users.domain.vo.Email;
import com.edu_plateforme.users.domain.vo.EmergencyContact;


public record SubmitStudentPreInscriptionCommand(String fistName,
                                                 String lastName,
                                                 Address address,
                                                 BirthDate birthDate,
                                                 EmergencyContact emergencyContact,
                                                 String fieldOfStudyId,
                                                 String school

) {
}
