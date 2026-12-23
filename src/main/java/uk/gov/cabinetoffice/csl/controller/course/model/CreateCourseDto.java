package uk.gov.cabinetoffice.csl.controller.course.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uk.gov.cabinetoffice.csl.domain.learningcatalogue.CourseLevel;
import uk.gov.cabinetoffice.csl.domain.learningcatalogue.CourseStatus;
import uk.gov.cabinetoffice.csl.domain.learningcatalogue.CourseVisibility;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CreateCourseDto {

    @NotNull
    private CourseVisibility visibility;
    @NotNull
    private String title;
    private String topicId;
    @NotNull
    @Size(max = 160)
    private String shortDescription;
    @NotNull
    @Size(max = 1500)
    private String description;
    private String learningOutcomes;
    private String preparation;
    private final CourseStatus status = CourseStatus.DRAFT;
    private CourseLevel level;

}
