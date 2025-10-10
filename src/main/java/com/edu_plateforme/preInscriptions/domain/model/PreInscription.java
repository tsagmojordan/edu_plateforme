package com.edu_plateforme.preInscriptions.domain.model;

import com.edu_plateforme.preInscriptions.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionDocumentsRequired;
import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionFeesPayment;
import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionReference;
import com.edu_plateforme.preInscriptions.domain.vo.ValidatorPreInscriptionUser;

import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class PreInscription {

    String userId;

    private Date createdAt;

    private boolean isDeleted;

    PreInscriptionReference preInscriptionReference;

    String schoolId;

    String fieldOfStudyId;

    List<PreInscriptionDocumentsRequired> preInscriptionDocumentsRequired;

    PreInscriptionFeesPayment preInscriptionFeesPayment;


    List<ValidatorPreInscriptionUser> preInscriptionValidators;

    ServiceCurrentlyProcessingPreInscriptionEnum serviceCurrentlyProcessingPreInscription;

    PreInscriptionStatus preInscriptionStatus;

    Optional<String> reasonIfPreInscriptionIsRejected;

//    public static PreInscription create(String userId,
//                                        String schoolId,
//                                        String schoolName,
//                                        String fieldOfStudyId,
//                                        PreInscriptionFeesPayment preInscriptionFeesPayment,
//                                        List<PreInscriptionDocumentsRequired> preInscriptionDocumentsRequired){
//
//        PreInscription preInscription = new PreInscription();
//        preInscription.userId = userId;
//        preInscription.schoolId = schoolId;
//        preInscription.fieldOfStudyId = fieldOfStudyId;
//        preInscription.preInscriptionFeesPayment = preInscriptionFeesPayment;
//        preInscription.preInscriptionDocumentsRequired = preInscriptionDocumentsRequired;
//        preInscription.createdAt = new Date();
//        preInscription.preInscriptionStatus = PreInscriptionStatus.PENDING;
//        preInscription.preInscriptionReference= new PreInscriptionReference(schoolName);
//
//        return new PreInscription(
//
//        );
//}


    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isDeleted() {
        return isDeleted;
    }

    public void setDeleted(boolean deleted) {
        isDeleted = deleted;
    }

    public PreInscriptionReference getPreInscriptionReference() {
        return preInscriptionReference;
    }

    public void setPreInscriptionReference(PreInscriptionReference preInscriptionReference) {
        this.preInscriptionReference = preInscriptionReference;
    }

    public String getSchoolId() {
        return schoolId;
    }

    public void setSchoolId(String schoolId) {
        this.schoolId = schoolId;
    }

    public String getFieldOfStudyId() {
        return fieldOfStudyId;
    }

    public void setFieldOfStudyId(String fieldOfStudyId) {
        this.fieldOfStudyId = fieldOfStudyId;
    }

    public List<PreInscriptionDocumentsRequired> getPreInscriptionDocumentsRequired() {
        return preInscriptionDocumentsRequired;
    }

    public void setPreInscriptionDocumentsRequired(List<PreInscriptionDocumentsRequired> preInscriptionDocumentsRequired) {
        this.preInscriptionDocumentsRequired = preInscriptionDocumentsRequired;
    }

    public PreInscriptionFeesPayment getPreInscriptionFeesPayment() {
        return preInscriptionFeesPayment;
    }

    public void setPreInscriptionFeesPayment(PreInscriptionFeesPayment preInscriptionFeesPayment) {
        this.preInscriptionFeesPayment = preInscriptionFeesPayment;
    }

    public List<ValidatorPreInscriptionUser> getPreInscriptionValidators() {
        return preInscriptionValidators;
    }

    public void setPreInscriptionValidators(List<ValidatorPreInscriptionUser> preInscriptionValidators) {
        this.preInscriptionValidators = preInscriptionValidators;
    }

    public ServiceCurrentlyProcessingPreInscriptionEnum getServiceCurrentlyProcessingPreInscription() {
        return serviceCurrentlyProcessingPreInscription;
    }

    public void setServiceCurrentlyProcessingPreInscription(ServiceCurrentlyProcessingPreInscriptionEnum serviceCurrentlyProcessingPreInscription) {
        this.serviceCurrentlyProcessingPreInscription = serviceCurrentlyProcessingPreInscription;
    }

    public PreInscriptionStatus getPreInscriptionStatus() {
        return preInscriptionStatus;
    }

    public void setPreInscriptionStatus(PreInscriptionStatus preInscriptionStatus) {
        this.preInscriptionStatus = preInscriptionStatus;
    }

    public Optional<String> getReasonIfPreInscriptionIsRejected() {
        if (reasonIfPreInscriptionIsRejected==null){
           return Optional.of("Not available");
        }
        return reasonIfPreInscriptionIsRejected;
    }

    public void setReasonIfPreInscriptionIsRejected(Optional<String> reasonIfPreInscriptionIsRejected) {
        this.reasonIfPreInscriptionIsRejected = reasonIfPreInscriptionIsRejected;
    }
}
