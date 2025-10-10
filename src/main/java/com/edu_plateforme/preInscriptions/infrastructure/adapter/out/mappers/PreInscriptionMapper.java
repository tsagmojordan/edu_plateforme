package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.mappers;

import com.edu_plateforme.preInscriptions.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.preInscriptions.domain.model.PreInscription;
import com.edu_plateforme.preInscriptions.domain.vo.ValidatorPreInscriptionUser;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities.PreInscriptionDao;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities.PreInscriptionDocumentsRequiredDao;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities.PreInscriptionFeesPaymentDao;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities.ValidatorPreInscriptionUserDao;
import org.mapstruct.Mapper;
import java.util.List;


@Mapper(componentModel = "spring")
public class PreInscriptionMapper {

    public PreInscriptionDao DomainModelToDaoEntity(PreInscription preInscription) {

        List<ValidatorPreInscriptionUserDao> validators = preInscription.getPreInscriptionValidators()
                .stream()
                .map(validator -> ValidatorPreInscriptionUserDao.builder()
                        .validatorName(validator.validatorName())
                        .preInscriptionStatus(validator.preInscriptionStatus())
                        .validatorUserId(validator.validatorId())
                        .service(validator.service())
                        .build())
                .toList();

        PreInscriptionFeesPaymentDao payment = PreInscriptionFeesPaymentDao.builder()
                .paymentCode(preInscription.getPreInscriptionFeesPayment().paymentCode())
                .paymentAgency(preInscription.getPreInscriptionFeesPayment().paymentAgency())
                .paymentMethod(preInscription.getPreInscriptionFeesPayment().paymentMethod())
                .build();

        List<PreInscriptionDocumentsRequiredDao> documents = preInscription.getPreInscriptionDocumentsRequired()
                .stream()
                .map(document -> PreInscriptionDocumentsRequiredDao.builder()
                        .documentsLink(document.documentsLink())
                        .documentsName(document.documentsName())
                        .documentsType(document.documentsType())
                        .build()
                ).toList();


        return PreInscriptionDao.builder()
                .preInscriptionValidators(validators)
                .preInscriptionStatus(preInscription.getPreInscriptionStatus())
                .preInscriptionReference(preInscription.getPreInscriptionReference().reference())
                .createdAt(preInscription.getCreatedAt())
                .fieldOfStudyId(preInscription.getFieldOfStudyId())
                .reasonIfPreInscriptionIsRejected(preInscription.getReasonIfPreInscriptionIsRejected().get())
                .preInscriptionFeesPayment(payment)
                .serviceCurrentlyProcessingPreInscription(preInscription.getServiceCurrentlyProcessingPreInscription())
                .preInscriptionDocumentsRequired(documents)
                .schoolId(preInscription.getSchoolId())
                .isDeleted(preInscription.isDeleted())
                .preInscriptionStatus(preInscription.getPreInscriptionStatus())
                .userId(preInscription.getUserId())
                .build();
    }


}
