package DAO.Text;

import DAO.Interface.IStudentDAO;
import DAO.Interface.ISubjectDAO;
import Models.StudentDTO;
import Models.SubjectDTO;

import java.util.List;

public class StudentTextDAO implements IStudentDAO {

    @Override
    public List<StudentDTO> getAllStudents() {
        return List.of();
    }

    @Override
    public void saveStudent(StudentDTO student) {

    }
}
