package DAO.Text;

import DAO.Interface.IAbsenceDAO;
import Models.AbsenceDTO;

import java.util.List;

public class AbsenceTextDAO implements IAbsenceDAO {
    @Override
    public List<AbsenceDTO> getAllAbsences() {
        return List.of();
    }

    @Override
    public void saveAbsence(AbsenceDTO absence) {

    }
}
