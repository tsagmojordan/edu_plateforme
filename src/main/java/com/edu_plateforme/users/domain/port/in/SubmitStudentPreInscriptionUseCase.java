package com.edu_plateforme.users.domain.port.in;

import com.edu_plateforme.users.application.command.SubmitStudentPreInscriptionCommand;

public interface SubmitStudentPreInscriptionUseCase {
    void submitPreInscription(SubmitStudentPreInscriptionCommand command);
}
