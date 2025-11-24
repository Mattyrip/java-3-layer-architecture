package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.IAbsenceDAO;
import DataAccess.Models.AbsenceDTO;

import java.util.List;

public class AbsenceSqlDAO implements IAbsenceDAO {

    @Override
    public List<AbsenceDTO> getAllAbsences() {
        return List.of();
    }

    @Override
    public void saveAbsence(AbsenceDTO absence) {

    }
}
