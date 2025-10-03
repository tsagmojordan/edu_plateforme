package com.edu_plateforme.courses.domain.model;

public record TitleInformation(
        String courseTitle,
        String courseCreationDate,
        String courseAuthorName,
        String courseDuration,
        CourseLanguageEnum courseLanguageEnum
) {
}
