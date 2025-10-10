package com.edu_plateforme.preInscriptions.domain.port.out;

import com.edu_plateforme.preInscriptions.domain.model.PreInscription;

public interface PreInscriptionDomainOutPutRepository {

    void save(PreInscription preInscription);

}
