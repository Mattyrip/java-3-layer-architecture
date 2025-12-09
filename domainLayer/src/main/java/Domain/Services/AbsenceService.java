package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.AbsenceDTO;
import Domain.Mappers.LessonDomainMapper;
import Domain.Mappers.StudentDomainMapper;
import Domain.Models.LessonDomainModel;
import Domain.Models.StudentDomainModel;

import java.time.LocalDate;

public class AbsenceService {

    public static void markAbsent(StudentDomainModel student,
                                  LessonDomainModel lesson,
                                  LocalDate date) {

        GlobalConfig.connector.open();

        AbsenceDTO dto = new AbsenceDTO();
        dto.setStudent(StudentDomainMapper.toDTO(student));
        dto.setLesson(LessonDomainMapper.toDTO(lesson));
        dto.setDate(date);

        GlobalConfig.connector.getAbsenceDAO().saveAbsence(dto);
    }
}
