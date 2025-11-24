package DataAccess.DAO.Interface;

import DataAccess.Models.AbsenceDTO;

import java.util.List;

public interface IAbsenceDAO {
    List<AbsenceDTO> getAllAbsences();
    void saveAbsence(AbsenceDTO absence);
}
