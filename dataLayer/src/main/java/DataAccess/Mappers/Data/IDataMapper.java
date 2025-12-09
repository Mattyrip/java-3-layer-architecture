package DataAccess.Mappers.Data;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public abstract class IDataMapper<T> {

    public List<T> toDTOList(ResultSet rs) throws SQLException {
        List<T> list = new ArrayList<>();
        while (rs.next()) {
            list.add(toDTO(rs));
        }
        return list;
    }

    public abstract T toDTO(ResultSet rs) throws SQLException;
}
