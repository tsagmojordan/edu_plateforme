package com.edu_plateforme.preInscriptions.domain.port.in;

import com.edu_plateforme.preInscriptions.application.command.SubmitStudentPreInscriptionCommand;
import com.edu_plateforme.preInscriptions.application.dto.PreInscriptionSubmittedDtoResponse;

public interface SubmitStudentPreInscriptionUseCase {
    PreInscriptionSubmittedDtoResponse submitPreInscription(SubmitStudentPreInscriptionCommand command);
}
