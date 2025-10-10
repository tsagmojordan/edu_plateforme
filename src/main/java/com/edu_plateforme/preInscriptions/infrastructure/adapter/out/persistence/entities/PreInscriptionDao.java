package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities;



import com.edu_plateforme.preInscriptions.domain.enums.PreInscriptionStatus;
import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import jakarta.annotation.Nullable;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "Pre_Inscription")
public class PreInscriptionDao {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(nullable = false)
    String userId;

    @Column(nullable = false)
    private Date createdAt;

    @Column(nullable = false)
    private boolean isDeleted;

    @Column(unique = true)
    private String preInscriptionReference;

    @Column(nullable = false)
    private String schoolId;

    @Column(nullable = false)
    private String fieldOfStudyId;

    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<PreInscriptionDocumentsRequiredDao> preInscriptionDocumentsRequired;
    @OneToOne(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private PreInscriptionFeesPaymentDao preInscriptionFeesPayment;
    @OneToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private List<ValidatorPreInscriptionUserDao> preInscriptionValidators;
    @Enumerated(EnumType.STRING)
    private ServiceCurrentlyProcessingPreInscriptionEnum serviceCurrentlyProcessingPreInscription;
    @Enumerated(EnumType.STRING)
    private PreInscriptionStatus preInscriptionStatus;

    @Column(nullable = true)
    private String reasonIfPreInscriptionIsRejected;
}
