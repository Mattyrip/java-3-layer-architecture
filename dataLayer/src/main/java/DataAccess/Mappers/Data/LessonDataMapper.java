package DataAccess.Mappers.Data;

import DataAccess.Models.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LessonDataMapper extends IDataMapper<LessonDTO> {

    @Override
    public LessonDTO toDTO(ResultSet rs) throws SQLException {

        SubjectDTO subject = new SubjectDTO();
        subject.setId(rs.getLong("SUBJECT_ID"));
        subject.setName(rs.getString("SUBJECT_NAME"));

        TeacherDTO teacher = new TeacherDTO();
        teacher.setId(rs.getLong("TEACHER_ID"));
        teacher.setFirstName(rs.getString("TEACHER_FIRST"));
        teacher.setLastName(rs.getString("TEACHER_LAST"));

        LessonDTO dto = new LessonDTO();
        dto.setId(rs.getLong("ID"));
        dto.setSubject(subject);
        dto.setTeacher(teacher);
        dto.setDayOfWeek(java.time.DayOfWeek.valueOf(rs.getString("DAY_OF_WEEK")));
        dto.setTimeSlot(rs.getInt("TIME_SLOT"));
        dto.setSchoolYear(rs.getString("SCHOOL_YEAR"));

        return dto;
    }
}
