package com.edu_plateforme.courses.domain.model;

public class Course {
    private final CourseId id;
    private final CourseCode code;
    private TitleInformation title;
    private List<LearningObjective> objectives;
    private List<Skill> skills;
    private List<Prerequisite> prerequisites;

    private CategoryReference category;
    private List<Module> modules;
    private List<Assessment> assessments;

    private List<AuthorReference> authors;

    private Language language;
    private EstimatedDuration duration;
    private CourseMode mode;

    private CourseStatus status;

    private EnrollmentCount enrollmentCount;
    private AverageProgress averageProgress;
    private Certification certification;
    private Rating averageRating;

    public Course(CourseId id, CourseCode code) {
        this.id = id;
        this.code = code;
    }
}
