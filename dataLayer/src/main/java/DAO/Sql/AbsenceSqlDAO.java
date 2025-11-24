package DAO.Sql;

import DAO.Interface.IAbsenceDAO;
import DAO.Interface.ILessonDAO;
import Models.AbsenceDTO;
import Models.LessonDTO;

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
