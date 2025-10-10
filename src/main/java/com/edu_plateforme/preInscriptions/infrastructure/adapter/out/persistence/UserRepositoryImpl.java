package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence;

import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import com.edu_plateforme.preInscriptions.domain.port.out.UserRepository;
import com.edu_plateforme.shared.UserWorkingInServiceInformation;
import org.springframework.stereotype.Service;

@Service
public class UserRepositoryImpl implements UserRepository {
    @Override
    public UserWorkingInServiceInformation getPrescriptionValidatorId(ServiceCurrentlyProcessingPreInscriptionEnum service) {
        return null;
    }
}
