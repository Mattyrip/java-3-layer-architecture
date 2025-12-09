package DataAccess.DAO.Interface;

import DataAccess.Models.LessonDTO;

import java.util.List;

public interface ILessonDAO {
    List<LessonDTO> getAllLessons();
    void saveLesson(LessonDTO lesson);
    List<LessonDTO> getLessonsByYear(String year);
    List<LessonDTO> getLessonsByTeacher(Long teacherId);

}
