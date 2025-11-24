package Domain.Models;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class EnrollmentDomainModel {
    Long id;
    StudentDomainModel student;
    LessonDomainModel lesson;
}