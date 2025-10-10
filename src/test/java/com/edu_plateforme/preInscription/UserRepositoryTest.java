package com.edu_plateforme.preInscription;

import com.edu_plateforme.preInscriptions.domain.enums.ServiceCurrentlyProcessingPreInscriptionEnum;
import com.edu_plateforme.preInscriptions.infrastructure.adapter.out.persistence.UserRepositoryImpl;
import com.edu_plateforme.shared.UserWorkingInServiceInformation;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class UserRepositoryTest {


    @Test
    public void test1(){
        UserRepositoryImpl userRepository= new UserRepositoryImpl();
        UserWorkingInServiceInformation userWorkingInServiceInformation= userRepository.getPrescriptionValidatorId(ServiceCurrentlyProcessingPreInscriptionEnum.FINANCIAL_SERVICE);
        System.out.println(userWorkingInServiceInformation.toString());
    }
}
