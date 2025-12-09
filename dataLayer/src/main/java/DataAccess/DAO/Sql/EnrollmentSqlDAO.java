package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.IEnrollmentDAO;
import DataAccess.Mappers.Data.EnrollmentDataMapper;
import DataAccess.Models.EnrollmentDTO;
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
}
