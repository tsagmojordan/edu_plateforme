package com.edu_plateforme.users.domain.vo;

import com.edu_plateforme.users.domain.enums.PaymentAgencyEnum;

public record PreInscriptionFeesPayment(String paymentMethod, String paymentCode, PaymentAgencyEnum paymentAgency) {

}
