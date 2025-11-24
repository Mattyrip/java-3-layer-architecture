package DAO.Interface;

import Models.LessonDTO;

import java.util.List;

public interface ILessonDAO {
    List<LessonDTO> getAllLessons();
    void saveLesson(LessonDTO lesson);
}
