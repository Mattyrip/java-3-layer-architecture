package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.ITeacherDAO;
import DataAccess.Mappers.Data.TeacherDataMapper;
import DataAccess.Models.TeacherDTO;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@RequiredArgsConstructor
public class TeacherSqlDAO implements ITeacherDAO {
    private final Connection connection;

    @Override
    public List<TeacherDTO> getAllTeachers() {
        String sql = "SELECT ID, FIRST_NAME, LAST_NAME, LOGIN, PASSWORD_HASH FROM TEACHER";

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
        String sql = "INSERT INTO TEACHER (FIRST_NAME, LAST_NAME, LOGIN, PASSWORD_HASH) VALUES (?, ?, ?, ?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            //params
            stmt.setString(1, teacher.getFirstName());
            stmt.setString(2, teacher.getLastName());
            stmt.setString(3, teacher.getLogin());
            stmt.setString(4, teacher.getPasswordHash());

            // Execute
            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating teacher failed, no rows affected.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save teacher: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean loginExists(String login) {
        String sql = "SELECT COUNT(*) FROM TEACHER WHERE LOGIN = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, login);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1) > 0;
                }
                return false;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Failed to check login existence", e);
        }
    }

    @Override
    public TeacherDTO getByLogin(String login) {
        String sql = "SELECT ID, FIRST_NAME, LAST_NAME, LOGIN, PASSWORD_HASH FROM TEACHER WHERE LOGIN = ?";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, login);

            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return new TeacherDataMapper().toDTO(rs);
                }
                return null;
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load teacher by login", e);
        }
    }
}
