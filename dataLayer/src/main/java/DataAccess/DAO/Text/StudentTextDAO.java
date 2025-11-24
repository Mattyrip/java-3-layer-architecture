package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.IStudentDAO;
import DataAccess.Models.StudentDTO;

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
