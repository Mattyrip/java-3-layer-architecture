package DataAccess.DAO.Interface;

import DataAccess.Models.SubjectDTO;

import java.util.List;

public interface ISubjectDAO {
    List<SubjectDTO> getAllSubjects();
    void saveSubject(SubjectDTO subject);
}
