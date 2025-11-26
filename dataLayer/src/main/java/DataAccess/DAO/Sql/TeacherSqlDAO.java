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

    }
}
