package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.ITeacherDAO;
import DataAccess.Models.TeacherDTO;

import java.util.List;

public class TeacherSqlDAO implements ITeacherDAO {
    @Override
    public List<TeacherDTO> getAllTeachers() {
        return List.of();
    }

    @Override
    public void saveTeacher(TeacherDTO teacher) {

    }
}
