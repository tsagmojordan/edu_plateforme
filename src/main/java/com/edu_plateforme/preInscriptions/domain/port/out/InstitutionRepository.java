package com.edu_plateforme.preInscriptions.domain.port.out;

import com.edu_plateforme.institution.domain.exceptions.InstitutionNotFoundException;
import com.edu_plateforme.shared.InstitutionInformation;

public interface InstitutionRepository {
    InstitutionInformation getInstitutionNameById(String id) ;
}
