package DAO.Interface;

import Models.SubjectDTO;

import java.util.List;

public interface ISubjectDAO {
    List<SubjectDTO> getAllSubjects();
    void saveSubject(SubjectDTO subject);
}
