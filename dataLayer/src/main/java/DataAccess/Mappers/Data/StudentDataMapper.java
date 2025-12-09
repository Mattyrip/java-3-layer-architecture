package DataAccess.Mappers.Data;

import DataAccess.Models.StudentDTO;

import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDataMapper extends IDataMapper<StudentDTO> {

    @Override
    public StudentDTO toDTO(ResultSet rs) throws SQLException {
        StudentDTO dto = new StudentDTO();
        dto.setId(rs.getLong("ID"));
        dto.setFirstName(rs.getString("FIRST_NAME"));
        dto.setLastName(rs.getString("LAST_NAME"));
        return dto;
    }
}
