package com.edu_plateforme.preInscriptions.infrastructure.config;

import com.edu_plateforme.preInscriptions.application.service.submitStudentPreInscriptionService;
import com.edu_plateforme.preInscriptions.domain.port.in.SubmitStudentPreInscriptionUseCase;
import com.edu_plateforme.preInscriptions.domain.port.out.EventPublisherPort;
import com.edu_plateforme.preInscriptions.domain.port.out.InstitutionRepository;
import com.edu_plateforme.preInscriptions.domain.port.out.PreInscriptionDomainOutPutRepository;
import com.edu_plateforme.preInscriptions.domain.port.out.UserRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PreInscriptionConfiguration {

    @Bean
    public SubmitStudentPreInscriptionUseCase submitStudentPreInscriptionUseCase(
            PreInscriptionDomainOutPutRepository preInscriptionDomainOutPutRepository,
            UserRepository userRepository,
            InstitutionRepository institutionRepository,
            EventPublisherPort publisher
    ){
        return new submitStudentPreInscriptionService(preInscriptionDomainOutPutRepository,userRepository, publisher,institutionRepository);
    }
}
