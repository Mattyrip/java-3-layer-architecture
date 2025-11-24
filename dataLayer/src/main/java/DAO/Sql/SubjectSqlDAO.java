package DAO.Sql;

import DAO.Interface.ISubjectDAO;
import Models.SubjectDTO;

import java.util.List;

public class SubjectSqlDAO implements ISubjectDAO {
    @Override
    public List<SubjectDTO> getAllSubjects() {
        return List.of();
    }

    @Override
    public void saveSubject(SubjectDTO subject) {

    }
}
