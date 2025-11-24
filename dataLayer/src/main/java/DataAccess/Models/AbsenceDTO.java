package DataAccess.Models;

import lombok.Data;
import java.time.LocalDate;

@Data
public class AbsenceDTO {
    private Long id;
    private StudentDTO student;
    private LessonDTO lesson;
    private LocalDate date;
}
