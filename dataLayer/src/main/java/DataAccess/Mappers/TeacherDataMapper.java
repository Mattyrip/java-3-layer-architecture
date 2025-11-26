package DataAccess.Mappers;

import DataAccess.Models.TeacherDTO;

import java.sql.ResultSet;
import java.sql.SQLException;

public class TeacherDataMapper extends IDataMapper<TeacherDTO> {

    @Override
    public TeacherDTO toDTO(ResultSet rs) throws SQLException {
        TeacherDTO dto = new TeacherDTO();
        dto.setId(rs.getLong("ID"));
        dto.setFirstName(rs.getString("FIRST_NAME"));
        dto.setLastName(rs.getString("LAST_NAME"));
        return dto;
    }
}
