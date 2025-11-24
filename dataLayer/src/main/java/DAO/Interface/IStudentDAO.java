package DAO.Interface;

import Models.StudentDTO;

import java.util.List;

public interface IStudentDAO {
    List<StudentDTO> getAllStudents();
    void saveStudent(StudentDTO student);
}
