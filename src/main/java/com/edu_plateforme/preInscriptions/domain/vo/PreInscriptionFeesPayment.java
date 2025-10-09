package com.edu_plateforme.preInscriptions.domain.vo;

import com.edu_plateforme.preInscriptions.domain.enums.PaymentAgencyEnum;

public record PreInscriptionFeesPayment(String paymentMethod, String paymentCode, PaymentAgencyEnum paymentAgency) {

}
