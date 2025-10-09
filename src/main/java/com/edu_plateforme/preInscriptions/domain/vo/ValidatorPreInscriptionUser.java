package com.edu_plateforme.preInscriptions.domain.vo;

import com.edu_plateforme.preInscriptions.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;

public record ValidatorPreInscriptionUser(String validatorId,
                                          String validatorName,
                                          ServiceCurrentlyProcessingPreInscriptionEnum service,
                                          PreInscriptionStatus preInscriptionStatus) {
}
