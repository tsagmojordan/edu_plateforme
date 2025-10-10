package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities;

import com.edu_plateforme.preInscriptions.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "Validator_PreInscription_User")
public class ValidatorPreInscriptionUserDao {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String validatorUserId;
    private String validatorName;
    @Enumerated(EnumType.STRING)
    private ServiceCurrentlyProcessingPreInscriptionEnum service;
    @Enumerated(EnumType.STRING)
    private PreInscriptionStatus preInscriptionStatus;
}
