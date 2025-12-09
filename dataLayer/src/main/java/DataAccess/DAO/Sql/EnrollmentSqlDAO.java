package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.IEnrollmentDAO;
import DataAccess.Mappers.Data.EnrollmentDataMapper;
import DataAccess.Models.EnrollmentDTO;
import DataAccess.Models.StudentDTO;
import lombok.RequiredArgsConstructor;

import java.sql.*;
import java.util.List;

@RequiredArgsConstructor
public class EnrollmentSqlDAO implements IEnrollmentDAO {

    private final Connection connection;

    @Override
    public List<EnrollmentDTO> getAllEnrollments() {
        String sql = """
            SELECT 
                E.ID as ENR_ID,
                S.ID as STUD_ID, S.FIRST_NAME, S.LAST_NAME,
                L.ID as LES_ID, L.DAY_OF_WEEK, L.TIME_SLOT, L.SCHOOL_YEAR,
                L.SUBJECT_ID, L.TEACHER_ID
            FROM ENROLLMENT E
            JOIN STUDENT S ON E.STUDENT_ID = S.ID
            JOIN LESSON L ON E.LESSON_ID = L.ID
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            EnrollmentDataMapper mapper = new EnrollmentDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load enrollments", e);
        }
    }

    @Override
    public void saveEnrollment(EnrollmentDTO enrollment) {
        String sql = "INSERT INTO ENROLLMENT (STUDENT_ID, LESSON_ID) VALUES (?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, enrollment.getStudent().getId());
            stmt.setLong(2, enrollment.getLesson().getId());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save enrollment", e);
        }
    }

    @Override
    public List<StudentDTO> getStudentsForLesson(long lessonId) {
        String sql = """
        SELECT 
            S.ID, S.FIRST_NAME, S.LAST_NAME
        FROM ENROLLMENT E
        JOIN STUDENT S ON E.STUDENT_ID = S.ID
        WHERE E.LESSON_ID = ?
    """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, lessonId);
            ResultSet rs = stmt.executeQuery();

            // No dedicated mapper → map manually (same style as other DAOs)
            List<StudentDTO> students = new java.util.ArrayList<>();

            while (rs.next()) {
                StudentDTO s = new StudentDTO();
                s.setId(rs.getLong("ID"));
                s.setFirstName(rs.getString("FIRST_NAME"));
                s.setLastName(rs.getString("LAST_NAME"));
                students.add(s);
            }

            return students;

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load students for lesson " + lessonId, e);
        }
    }

    @Override
    public List<EnrollmentDTO> getEnrollmentsByLesson(Long lessonId) {
        String sql = """
        SELECT 
            E.ID as ENR_ID,
            S.ID as STUD_ID, S.FIRST_NAME, S.LAST_NAME,
            L.ID as LES_ID, L.DAY_OF_WEEK, L.TIME_SLOT, L.SCHOOL_YEAR,
            L.SUBJECT_ID, L.TEACHER_ID
        FROM ENROLLMENT E
        JOIN STUDENT S ON E.STUDENT_ID = S.ID
        JOIN LESSON L ON E.LESSON_ID = L.ID
        WHERE L.ID = ?
    """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, lessonId);
            ResultSet rs = stmt.executeQuery();

            EnrollmentDataMapper mapper = new EnrollmentDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load enrollments for lesson " + lessonId, e);
        }
    }


}
