package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.ILessonDAO;
import DataAccess.Models.LessonDTO;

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

