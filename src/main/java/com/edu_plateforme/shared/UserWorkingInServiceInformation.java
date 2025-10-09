package com.edu_plateforme.shared;

import com.edu_plateforme.preInscriptions.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;

public record UserWorkingInServiceInformation (String validatorId,
                                               String validatorName
                                               ){
}
