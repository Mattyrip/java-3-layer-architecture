package DAO.Interface;

import Models.AbsenceDTO;

import java.util.List;

public interface IAbsenceDAO {
    List<AbsenceDTO> getAllAbsences();
    void saveAbsence(AbsenceDTO absence);
}
