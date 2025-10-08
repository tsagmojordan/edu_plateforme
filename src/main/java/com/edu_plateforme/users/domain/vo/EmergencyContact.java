package com.edu_plateforme.users.domain.vo;

import javax.management.relation.RelationType;

public record EmergencyContact(RelationType relation,PhoneNumber phoneNumber, String name) {
}
