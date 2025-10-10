package com.edu_plateforme.preInscriptions.application.service;

import com.edu_plateforme.preInscriptions.application.command.SubmitStudentPreInscriptionCommand;
import com.edu_plateforme.preInscriptions.application.dto.PreInscriptionSubmittedDtoResponse;
import com.edu_plateforme.preInscriptions.application.exceptions.PreInscriptionFailedException;
import com.edu_plateforme.preInscriptions.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import com.edu_plateforme.preInscriptions.domain.port.out.EventPublisherPort;
import com.edu_plateforme.preInscriptions.domain.port.out.InstitutionRepository;
import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionReference;
import com.edu_plateforme.shared.*;
import com.edu_plateforme.preInscriptions.domain.model.PreInscription;
import com.edu_plateforme.preInscriptions.domain.port.in.SubmitStudentPreInscriptionUseCase;
import com.edu_plateforme.preInscriptions.domain.port.out.PreInscriptionDomainOutPutRepository;
import com.edu_plateforme.preInscriptions.domain.port.out.UserRepository;
import com.edu_plateforme.preInscriptions.domain.vo.ValidatorPreInscriptionUser;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Logger;


public class submitStudentPreInscriptionService implements SubmitStudentPreInscriptionUseCase {

    private final PreInscriptionDomainOutPutRepository preInscriptionDomainOutPutRepository;
    private final UserRepository userRepository;
    private final EventPublisherPort publisher;
    private final InstitutionRepository institutionRepository;
    private static final Logger log = Logger.getLogger(submitStudentPreInscriptionService.class.getName());

        public submitStudentPreInscriptionService(PreInscriptionDomainOutPutRepository preInscriptionDomainOutPutRepository, UserRepository userRepository, EventPublisherPort publisher, InstitutionRepository institutionRepository) {
        this.preInscriptionDomainOutPutRepository = preInscriptionDomainOutPutRepository;
        this.userRepository = userRepository;
        this.publisher = publisher;
        this.institutionRepository = institutionRepository;
    }

    public PreInscriptionSubmittedDtoResponse submitPreInscription(SubmitStudentPreInscriptionCommand command) {
        log.info("a new pre-inscription has been submitted by user with id: " + command.userId());
        PreInscription preInscription = new PreInscription();
        List<ValidatorPreInscriptionUser> validatorPreInscriptionUsers = new ArrayList<>();

        log.info("fetching institution information for school with id: " + command.schoolId());
        InstitutionInformation institution= institutionRepository.getInstitutionNameById(command.schoolId());

        log.info("assigning validators to pre-inscription for each service");
        for (int i = 0; i < ServiceCurrentlyProcessingPreInscriptionEnum.values().length; i++) {
            UserWorkingInServiceInformation userWorkingInServiceInformation = userRepository.getPrescriptionValidatorId(ServiceCurrentlyProcessingPreInscriptionEnum.values()[i]);
            ValidatorPreInscriptionUser validator = new ValidatorPreInscriptionUser(userWorkingInServiceInformation.validatorId(), userWorkingInServiceInformation.validatorName(), ServiceCurrentlyProcessingPreInscriptionEnum.values()[i], PreInscriptionStatus.PENDING);
            validatorPreInscriptionUsers.add(validator);
            log.info("validator assigned to pre-inscription: " + validator.toString());
        }
        log.info("fetching fields of study for the institution: "+institution.institutionName());
        List<FieldOfStudyInformation> fieldOfStudyInformation = institution.fieldOfStudyInformationList();

        log.info("verifying that field of study exist in that institution");
        for(int i =0 ; i < fieldOfStudyInformation.size(); i++ ){
            if (fieldOfStudyInformation.get(i).fieldOfStudyId().equals(command.fieldOfStudyId())){
                log.info("field of study has been found");
                break;
            }else {
                log.info("field of study has not been found");
                throw new PreInscriptionFailedException("the field of study : "
                        +institution.fieldOfStudyInformationList().get(i).fieldOfStudyName()
                        +" doesn't exist in institution:"
                        +institution.institutionName());
            }
        }

        preInscription.setPreInscriptionValidators(validatorPreInscriptionUsers);
        preInscription.setUserId(command.userId());
        preInscription.setSchoolId(institution.id());

        preInscription.setFieldOfStudyId(command.fieldOfStudyId());
        preInscription.setPreInscriptionDocumentsRequired(command.preInscriptionDocumentsRequired());
        preInscription.setPreInscriptionFeesPayment(command.preInscriptionFeesPayment());
        preInscription.setServiceCurrentlyProcessingPreInscription(ServiceCurrentlyProcessingPreInscriptionEnum.REGULATION_SERVICE);
        preInscription.setDeleted(false);
        preInscription.setCreatedAt(new Date());
        preInscription.setPreInscriptionStatus(PreInscriptionStatus.PENDING);
        preInscription.setPreInscriptionReference(new PreInscriptionReference(institution.institutionName(),""));

        log.info("pre-inscription has been created successfully with reference number:" +preInscription.getPreInscriptionReference().reference());
        log.info("saving pre-inscription to database");
        preInscriptionDomainOutPutRepository.save(preInscription);
        log.info("sending event to notify pre-inscription has been created");
        publisher.publishEvent(preInscription);
        return new PreInscriptionSubmittedDtoResponse(preInscription.getPreInscriptionReference().toString(), command.userId());

    }
}
