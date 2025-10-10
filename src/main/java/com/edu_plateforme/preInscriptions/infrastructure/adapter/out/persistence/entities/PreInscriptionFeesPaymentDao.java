package com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.entities;

import com.edu_plateforme.preInscriptions.domain.enums.PaymentAgencyEnum;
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
@Table(name = "Pre_Inscription_Fees_Payment")
public class PreInscriptionFeesPaymentDao {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;
    private String paymentMethod;
    @Column(unique = true)
    private String paymentCode;
    @Enumerated(EnumType.STRING)
    private PaymentAgencyEnum paymentAgency;
}
