package DAO.Sql;

import DAO.Interface.ILessonDAO;
import Models.LessonDTO;

import java.util.List;

public class LessonSqlDAO implements ILessonDAO {
    @Override
    public List<LessonDTO> getAllLessons() {
        return List.of();
    }

    @Override
    public void saveLesson(LessonDTO lesson) {

    }
}
