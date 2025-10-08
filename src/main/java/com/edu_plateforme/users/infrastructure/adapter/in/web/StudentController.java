package com.edu_plateforme.users.infrastructure.adapter.in.web;

import com.edu_plateforme.users.application.dto.PreInscriptionSubmittedDtoResponse;
import com.edu_plateforme.users.infrastructure.adapter.in.dto.PreInscriptionDetailsDtoRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class StudentController {

    @PostMapping("/student/pre-inscription")
    public PreInscriptionSubmittedDtoResponse submitPreInscription(@RequestBody PreInscriptionDetailsDtoRequest preInscriptionDetails){
        return null;
    }


}
