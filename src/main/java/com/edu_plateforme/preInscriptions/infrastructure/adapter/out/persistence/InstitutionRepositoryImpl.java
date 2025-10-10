package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence;

import com.edu_plateforme.preInscriptions.domain.port.out.InstitutionRepository;
import com.edu_plateforme.shared.InstitutionInformation;
import org.springframework.stereotype.Service;

@Service
public class InstitutionRepositoryImpl implements InstitutionRepository {
    @Override
    public InstitutionInformation getInstitutionNameById(String id) {
        return null;
    }
}
