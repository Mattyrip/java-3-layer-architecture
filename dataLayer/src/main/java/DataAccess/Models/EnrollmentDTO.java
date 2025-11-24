package DataAccess.Models;

import lombok.Data;

@Data
public class EnrollmentDTO {
    private Long id;
    private StudentDTO student;
    private LessonDTO lesson;
}
