package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence;

import com.edu_plateforme.preInscriptions.domain.model.PreInscription;
import com.edu_plateforme.preInscriptions.domain.port.out.PreInscriptionDomainOutPutRepository;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.mappers.PreInscriptionMapper;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.Repositories.IPreInscriptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PreInscriptionDomainOutPutRepositoryImpl implements PreInscriptionDomainOutPutRepository {

    private final IPreInscriptionRepository preInscriptionRepository;
    private final PreInscriptionMapper mapper;

    @Override
    public void save(PreInscription preInscription) {
        preInscriptionRepository.save(mapper.DomainModelToDaoEntity(preInscription));
    }
}
