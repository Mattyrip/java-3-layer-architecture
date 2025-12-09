package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.LessonDTO;
import Domain.Mappers.LessonDomainMapper;
import Domain.Models.LessonDomainModel;

import java.util.List;

public class LessonService {

    public static List<LessonDomainModel> getAllLessons() {
        GlobalConfig.connector.open();
        List<LessonDTO> lessons = GlobalConfig.connector.getLessonDAO().getAllLessons();
        return LessonDomainMapper.toDomainList(lessons);
    }

    public static void addLesson(LessonDomainModel lesson) {
        GlobalConfig.connector.open();
        LessonDTO dto = LessonDomainMapper.toDTO(lesson);
        GlobalConfig.connector.getLessonDAO().saveLesson(dto);
    }
    public static List<LessonDomainModel> getLessonsByYear(String year) {
        GlobalConfig.connector.open();
        List<LessonDTO> dtos = GlobalConfig.connector.getLessonDAO().getLessonsByYear(year);
        return LessonDomainMapper.toDomainList(dtos);
    }

    public static List<LessonDomainModel> getLessonsForTeacher(Long teacherId) {
        GlobalConfig.connector.open();
        List<LessonDTO> dtos =
                GlobalConfig.connector.getLessonDAO().getLessonsByTeacher(teacherId);
        return LessonDomainMapper.toDomainList(dtos);
    }

}
