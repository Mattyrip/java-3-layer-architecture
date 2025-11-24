package DAO.Text;

import DAO.Interface.ILessonDAO;
import DAO.Interface.ISubjectDAO;
import Models.LessonDTO;
import Models.SubjectDTO;

import java.util.List;

public class LessonTextDAO implements ILessonDAO {

    @Override
    public List<LessonDTO> getAllLessons() {
        return List.of();
    }

    @Override
    public void saveLesson(LessonDTO lesson) {

    }
}

