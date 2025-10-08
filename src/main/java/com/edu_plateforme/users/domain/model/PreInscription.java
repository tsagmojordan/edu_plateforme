package com.edu_plateforme.users.domain.model;

import com.edu_plateforme.users.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.users.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import com.edu_plateforme.users.domain.vo.PreInscriptionFeesPayment;
import com.edu_plateforme.users.domain.vo.PreInscriptionReference;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PreInscription {

    String userId;

    PreInscriptionReference preInscriptionReference;

    String schoolId;

    String fieldOfStudyId;

    List<PreInscriptionDocumentsRequired> preInscriptionDocumentsRequired;

    PreInscriptionFeesPayment preInscriptionFeesPayment;

    //list of validator containing users' id,service id, the status given to the pre-inscription
    List<Map<String,Map<String,PreInscriptionStatus>>> preInscriptionValidators;

    ServiceCurrentlyProcessingPreInscriptionEnum serviceCurrentlyProcessingPreInscription;

    PreInscriptionStatus preInscriptionStatus;

    Optional<String> reasonIfPreInscriptionIsRejected;

}
