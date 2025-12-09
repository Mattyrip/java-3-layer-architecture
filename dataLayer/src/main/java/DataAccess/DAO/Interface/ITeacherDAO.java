package DataAccess.DAO.Interface;

import DataAccess.Models.TeacherDTO;

import java.util.List;

public interface ITeacherDAO {
    List<TeacherDTO> getAllTeachers();
    void saveTeacher(TeacherDTO teacher);
    boolean loginExists(String login);
    TeacherDTO getByLogin(String login);
}
