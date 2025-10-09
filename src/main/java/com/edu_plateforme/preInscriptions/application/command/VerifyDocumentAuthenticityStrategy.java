package com.edu_plateforme.preInscriptions.application.command;

import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionDocumentsRequired;
import com.edu_plateforme.shared.DocumentProvided;

public record VerifyDocumentAuthenticityStrategy(PreInscriptionDocumentsRequired document) {
}
