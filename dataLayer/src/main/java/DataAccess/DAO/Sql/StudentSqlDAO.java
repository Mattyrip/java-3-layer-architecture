package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.IStudentDAO;
import DataAccess.Mappers.Data.StudentDataMapper;
import DataAccess.Models.StudentDTO;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@RequiredArgsConstructor
public class StudentSqlDAO implements IStudentDAO {

    private final Connection connection;

    @Override
    public List<StudentDTO> getAllStudents() {
        String sql = "SELECT ID, FIRST_NAME, LAST_NAME FROM STUDENT";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            StudentDataMapper mapper = new StudentDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load students", e);
        }
    }

    @Override
    public void saveStudent(StudentDTO student) {
        String sql = "INSERT INTO STUDENT (FIRST_NAME, LAST_NAME) VALUES (?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, student.getFirstName());
            stmt.setString(2, student.getLastName());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating student failed, no rows affected.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save student: " + e.getMessage(), e);
        }
    }
}
