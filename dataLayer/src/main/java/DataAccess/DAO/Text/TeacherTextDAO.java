package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.ITeacherDAO;
import DataAccess.Models.TeacherDTO;

import java.util.List;

public class TeacherTextDAO implements ITeacherDAO {
    @Override
    public List<TeacherDTO> getAllTeachers() {
        return List.of();
    }

    @Override
    public void saveTeacher(TeacherDTO teacher) {

    }
}
