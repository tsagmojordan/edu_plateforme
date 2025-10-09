package com.edu_plateforme.preInscriptions.infrastructure.adapter.in.dto;



import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionDocumentsRequired;
import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionFeesPayment;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;



public record PreInscriptionDetailsDtoRequest(

        @NotBlank(message = "userId can't be empty")
        @NotNull(message = "userId can't be null")
        @Size(min = 10, max = 36, message = "userId must be 36 characters long")
        String userId,

        @NotBlank(message = "preInscriptionReference can't be empty")
        @NotNull(message = "preInscriptionReference can't be null")
        @Size(min = 10, max = 255, message = "preInscriptionReference must be 255 characters long")
        String schoolId,

        @Size(min = 10, max = 255, message = "field of study must not be less than 10 and more than 255")
        @NotNull(message = "field of study can't be null")
        @NotBlank(message = "field of study can't be empty")
        String fieldOfStudyId,

        @NotNull(message = "preInscriptionDocumentsRequired can't be null")
        @Size(min = 3, message = "preInscriptionDocumentsRequired can't be empty")
        List<PreInscriptionDocumentsRequired>preInscriptionDocumentsRequired,

        PreInscriptionFeesPayment preInscriptionFeesPayment





) {
}
