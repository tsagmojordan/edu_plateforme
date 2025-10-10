package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence;

import com.edu_plateforme.preInscriptions.domain.port.out.InstitutionRepository;
import com.edu_plateforme.shared.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;

@Service
public class InstitutionRepositoryImpl implements InstitutionRepository {
    @Override
    public InstitutionInformation getInstitutionNameById(String id) {
        return new InstitutionInformation("1","ENSPY",new Address("rue melen","CHU","Cameroun"),new PhoneNumber("+237",686683888L), new Email("ecole","polytechnique"),
                new ArrayList<>(Collections.singleton(new FieldOfStudyInformation("1", "informatique", "INF"))));
    }
}
