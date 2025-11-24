package DAO.Text;

import DAO.Interface.ISubjectDAO;
import DAO.Interface.ITeacherDAO;
import Models.TeacherDTO;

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
