package com.edu_plateforme.preInscriptions.domain.port.out;

import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import com.edu_plateforme.preInscriptions.domain.vo.ValidatorPreInscriptionUser;
import com.edu_plateforme.shared.UserWorkingInServiceInformation;

public interface UserRepository {
    UserWorkingInServiceInformation getPrescriptionValidatorId(ServiceCurrentlyProcessingPreInscriptionEnum service);

}
