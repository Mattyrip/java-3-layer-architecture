package DataAccess.Mappers.Text;

import DataAccess.Models.EnrollmentDTO;
import DataAccess.Models.LessonDTO;
import DataAccess.Models.StudentDTO;

public class EnrollmentTextMapper {

    // Format: id;studentId;lessonId
    public String toLine(EnrollmentDTO dto) {
        return dto.getId() + ";" +
                dto.getStudent().getId() + ";" +
                dto.getLesson().getId();
    }

    public EnrollmentDTO fromLine(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 3) return null;

            Long id = Long.parseLong(parts[0]);
            Long studentId = Long.parseLong(parts[1]);
            Long lessonId = Long.parseLong(parts[2]);

            StudentDTO student = new StudentDTO();
            student.setId(studentId);

            LessonDTO lesson = new LessonDTO();
            lesson.setId(lessonId);

            EnrollmentDTO dto = new EnrollmentDTO();
            dto.setId(id);
            dto.setStudent(student);
            dto.setLesson(lesson);

            return dto;

        } catch (Exception e) {
            return null;
        }
    }
}
