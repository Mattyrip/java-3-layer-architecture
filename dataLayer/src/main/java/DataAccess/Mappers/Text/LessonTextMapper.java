package DataAccess.Mappers.Text;

import DataAccess.Models.LessonDTO;
import DataAccess.Models.SubjectDTO;
import DataAccess.Models.TeacherDTO;

public class LessonTextMapper {

    // id;subjectId;teacherId;dayOfWeek;timeSlot;schoolYear
    public String toLine(LessonDTO dto) {
        return dto.getId() + ";" +
                dto.getSubject().getId() + ";" +
                dto.getTeacher().getId() + ";" +
                dto.getDayOfWeek().name() + ";" +
                dto.getTimeSlot() + ";" +
                dto.getSchoolYear();
    }

    public LessonDTO fromLine(String line) {
        try {
            String[] p = line.split(";");
            if (p.length != 6) return null;

            LessonDTO dto = new LessonDTO();
            dto.setId(Long.parseLong(p[0]));

            SubjectDTO subject = new SubjectDTO();
            subject.setId(Long.parseLong(p[1]));
            dto.setSubject(subject);

            TeacherDTO teacher = new TeacherDTO();
            teacher.setId(Long.parseLong(p[2]));
            dto.setTeacher(teacher);

            dto.setDayOfWeek(java.time.DayOfWeek.valueOf(p[3]));
            dto.setTimeSlot(Integer.parseInt(p[4]));
            dto.setSchoolYear(p[5]);

            return dto;
        } catch (Exception ex) {
            return null;
        }
    }
}
