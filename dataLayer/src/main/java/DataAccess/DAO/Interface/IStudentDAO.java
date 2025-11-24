package DataAccess.DAO.Interface;

import DataAccess.Models.StudentDTO;

import java.util.List;

public interface IStudentDAO {
    List<StudentDTO> getAllStudents();
    void saveStudent(StudentDTO student);
}
