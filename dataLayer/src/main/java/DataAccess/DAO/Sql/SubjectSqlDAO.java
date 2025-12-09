package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.ISubjectDAO;
import DataAccess.Mappers.Data.SubjectDataMapper;
import DataAccess.Models.SubjectDTO;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@RequiredArgsConstructor
public class SubjectSqlDAO implements ISubjectDAO {

    private final Connection connection;

    @Override
    public List<SubjectDTO> getAllSubjects() {
        String sql = "SELECT ID, NAME FROM SUBJECT";

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            SubjectDataMapper mapper = new SubjectDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load subjects", e);
        }
    }

    @Override
    public void saveSubject(SubjectDTO subject) {
        String sql = "INSERT INTO SUBJECT (NAME) VALUES (?)";

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, subject.getName());

            int affectedRows = stmt.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("Creating subject failed, no rows affected.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save subject: " + e.getMessage(), e);
        }
    }
}
