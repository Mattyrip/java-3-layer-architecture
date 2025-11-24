package Domain.Models;


import lombok.Builder;
import lombok.Value;
import java.time.DayOfWeek;

@Value
@Builder
public class LessonDomainModel {
    Long id;
    SubjectDomainModel subject;
    TeacherDomainModel teacher;
    DayOfWeek dayOfWeek;
    int timeSlot;
    String schoolYear;
}
