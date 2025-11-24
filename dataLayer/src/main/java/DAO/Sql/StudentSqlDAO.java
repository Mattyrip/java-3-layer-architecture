package DAO.Sql;

import DAO.Interface.IStudentDAO;
import Models.StudentDTO;

import java.util.List;

public class StudentSqlDAO implements IStudentDAO {
    @Override
    public List<StudentDTO> getAllStudents() {
        return List.of();
    }

    @Override
    public void saveStudent(StudentDTO student) {

    }
}
