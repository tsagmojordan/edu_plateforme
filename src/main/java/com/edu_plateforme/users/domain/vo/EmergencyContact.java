package com.edu_plateforme.users.domain.vo;

import com.edu_plateforme.shared.PhoneNumber;

import javax.management.relation.RelationType;

public record EmergencyContact(RelationType relation, PhoneNumber phoneNumber, String name) {
}
