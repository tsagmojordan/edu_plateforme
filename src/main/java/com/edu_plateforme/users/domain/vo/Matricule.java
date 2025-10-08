package com.edu_plateforme.users.domain.vo;

import java.util.Random;

public record Matricule() {

    private static final Random random = new Random();

    private static String generateStudentId(String major, int level, int year) {
        // 1️⃣ Deux lettres aléatoires
        char letter1 = (char) ('A' + random.nextInt(26));
        char letter2 = (char) ('A' + random.nextInt(26));

        // 2️⃣ Première lettre de la filière
        char majorInitial = Character.toUpperCase(major.charAt(0));

        // 3️⃣ Deux derniers chiffres de l'année
        int yearPart = year % 100;

        // 4️⃣ Deux chiffres aléatoires
        int number = random.nextInt(100);

        // 5️⃣ Assemblage : LLFYYNNL (ajout du niveau à la fin)
        return "" + letter1 + letter2 + majorInitial + String.format("%02d", yearPart)
                + String.format("%02d", number) + level;
    }
}
