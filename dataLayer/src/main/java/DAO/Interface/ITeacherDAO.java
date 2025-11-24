package DAO.Interface;

import Models.TeacherDTO;

import java.util.List;

public interface ITeacherDAO {
    List<TeacherDTO> getAllTeachers();
    void saveTeacher(TeacherDTO teacher);
}
