package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence;

import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import com.edu_plateforme.preInscriptions.domain.port.out.UserRepository;
import com.edu_plateforme.shared.UserWorkingInServiceInformation;
import org.springframework.data.crossstore.ChangeSetPersister;
import org.springframework.stereotype.Service;

@Service
public class UserRepositoryImpl implements UserRepository {
    @Override
    public UserWorkingInServiceInformation getPrescriptionValidatorId(ServiceCurrentlyProcessingPreInscriptionEnum service) {

        return switch (service){
            case FINANCIAL_SERVICE -> new UserWorkingInServiceInformation("1","Moussa");
            case SCHOOLING_SERVICE -> new UserWorkingInServiceInformation("2","Alpha");
            case REGULATION_SERVICE -> new UserWorkingInServiceInformation("3","brama");
            default -> new UserWorkingInServiceInformation("0","Not found");
        };
    }
}
