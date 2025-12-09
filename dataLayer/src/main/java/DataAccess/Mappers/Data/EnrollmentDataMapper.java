package DataAccess.Mappers.Data;

import DataAccess.Models.*;
import java.sql.ResultSet;
import java.sql.SQLException;

public class EnrollmentDataMapper extends IDataMapper<EnrollmentDTO> {

    @Override
    public EnrollmentDTO toDTO(ResultSet rs) throws SQLException {

        StudentDTO student = new StudentDTO();
        student.setId(rs.getLong("STUD_ID"));
        student.setFirstName(rs.getString("FIRST_NAME"));
        student.setLastName(rs.getString("LAST_NAME"));

        LessonDTO lesson = new LessonDTO();
        lesson.setId(rs.getLong("LES_ID"));
        lesson.setTimeSlot(rs.getInt("TIME_SLOT"));
        lesson.setDayOfWeek(java.time.DayOfWeek.valueOf(rs.getString("DAY_OF_WEEK")));
        lesson.setSchoolYear(rs.getString("SCHOOL_YEAR"));

        EnrollmentDTO dto = new EnrollmentDTO();
        dto.setId(rs.getLong("ENR_ID"));
        dto.setStudent(student);
        dto.setLesson(lesson);

        return dto;
    }

}
