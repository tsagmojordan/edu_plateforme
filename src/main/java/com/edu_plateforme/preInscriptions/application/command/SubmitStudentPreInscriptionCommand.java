package com.edu_plateforme.preInscriptions.application.command;

import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionDocumentsRequired;
import com.edu_plateforme.preInscriptions.domain.vo.PreInscriptionFeesPayment;


import java.util.List;


public record SubmitStudentPreInscriptionCommand(
                                                      String userId,

                                                      String schoolId,

                                                      String fieldOfStudyId,

                                                      List<PreInscriptionDocumentsRequired> preInscriptionDocumentsRequired,

                                                      PreInscriptionFeesPayment preInscriptionFeesPayment

) {
}
