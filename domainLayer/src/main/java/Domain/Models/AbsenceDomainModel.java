package Domain.Models;

import lombok.Builder;
import lombok.Value;
import java.time.LocalDate;

@Value
@Builder
public class AbsenceDomainModel {
    Long id;
    StudentDomainModel student;
    LessonDomainModel lesson;
    LocalDate date;
}
