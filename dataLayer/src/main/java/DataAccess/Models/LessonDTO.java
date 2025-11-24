package DataAccess.Models;

import lombok.Data;
import java.time.DayOfWeek;

@Data
public class LessonDTO {
    private Long id;
    private SubjectDTO subject;
    private TeacherDTO teacher;

    private DayOfWeek dayOfWeek;     // e.g. MONDAY
    private int timeSlot;            // e.g. 3
    private String schoolYear;       // e.g. "2025/2026"
}
