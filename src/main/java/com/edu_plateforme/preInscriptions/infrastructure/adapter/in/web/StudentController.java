package com.edu_plateforme.preInscriptions.infrastructure.adapter.in.web;

import com.edu_plateforme.preInscriptions.application.command.SubmitStudentPreInscriptionCommand;
import com.edu_plateforme.preInscriptions.application.dto.PreInscriptionSubmittedDtoResponse;
import com.edu_plateforme.preInscriptions.domain.port.in.SubmitStudentPreInscriptionUseCase;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.in.dto.PreInscriptionDetailsDtoRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
@Slf4j
public class StudentController {

    private final SubmitStudentPreInscriptionUseCase submitStudentPreInscriptionUseCase;

    @PostMapping("/student/pre-inscription")
    public PreInscriptionSubmittedDtoResponse submitPreInscription(@RequestBody @Valid PreInscriptionDetailsDtoRequest preInscriptionDetails) {
        log.info("Student pre-inscription submitted by user with id {}:", preInscriptionDetails.userId());
        SubmitStudentPreInscriptionCommand command = new SubmitStudentPreInscriptionCommand(
                preInscriptionDetails.userId(),
                preInscriptionDetails.schoolId(),
                preInscriptionDetails.fieldOfStudyId(),
                preInscriptionDetails.preInscriptionDocumentsRequired(),
                preInscriptionDetails.preInscriptionFeesPayment()
        );
        return submitStudentPreInscriptionUseCase.submitPreInscription(command);
    }


}
