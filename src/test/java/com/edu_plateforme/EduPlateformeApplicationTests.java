package com.edu_plateforme;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.modulith.core.ApplicationModules;
import org.springframework.modulith.docs.Documenter;

@SpringBootTest
class EduPlateformeApplicationTests {

    @Test
    void contextLoads() {
    }

    @Test
    public void applicationModules(){
        ApplicationModules modules = ApplicationModules.of(EduPlateformeApplication.class);
        modules.forEach(System.out::println);
        modules.verify();
    }


    @Test
    void createDocumentation(){
        ApplicationModules modules = ApplicationModules.of(EduPlateformeApplication.class);
        new Documenter(modules).writeDocumentation();
    }
}
