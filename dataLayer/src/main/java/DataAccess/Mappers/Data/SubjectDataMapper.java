package DataAccess.Mappers.Data;

import DataAccess.Models.SubjectDTO;

import java.sql.ResultSet;
import java.sql.SQLException;

public class SubjectDataMapper extends IDataMapper<SubjectDTO> {

    @Override
    public SubjectDTO toDTO(ResultSet rs) throws SQLException {
        SubjectDTO dto = new SubjectDTO();
        dto.setId(rs.getLong("ID"));
        dto.setName(rs.getString("NAME"));
        return dto;
    }
}
