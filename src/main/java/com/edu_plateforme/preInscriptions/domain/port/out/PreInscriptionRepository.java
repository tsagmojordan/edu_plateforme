package com.edu_plateforme.preInscriptions.domain.port.out;

import com.edu_plateforme.preInscriptions.domain.model.PreInscription;

public interface PreInscriptionRepository {

    void save(PreInscription preInscription);

}
