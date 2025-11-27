package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.ITeacherDAO;
import DataAccess.Mappers.TeacherDataMapper;
import DataAccess.Models.TeacherDTO;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class TeacherSqlDAO implements ITeacherDAO {
    private final Connection connection;

    @Override
    public List<TeacherDTO> getAllTeachers() {
        String sql = "SELECT ID, FIRST_NAME, LAST_NAME FROM TEACHER";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            TeacherDataMapper mapper = new TeacherDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load teachers", e);
        }
    }

    @Override
    public void saveTeacher(TeacherDTO teacher) {
        // SQL to insert the new teacher.
        String sql = "INSERT INTO TEACHER (FIRST_NAME, LAST_NAME) VALUES (?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            // Set the parameters from the DTO
            stmt.setString(1, teacher.getFirstName());
            stmt.setString(2, teacher.getLastName());

            // Execute the statement
            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating teacher failed, no rows affected.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save teacher: " + e.getMessage(), e);
        }
    }
}
