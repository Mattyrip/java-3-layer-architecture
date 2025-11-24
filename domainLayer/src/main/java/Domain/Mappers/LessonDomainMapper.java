package Domain.Mappers;

import DataAccess.Models.LessonDTO;
import Domain.Models.LessonDomainModel;

import java.util.ArrayList;
import java.util.List;

public class LessonDomainMapper {

    public static LessonDomainModel toDomain(LessonDTO dto) {
        if (dto == null) return null;
        return LessonDomainModel.builder()
                .id(dto.getId())
                .subject(SubjectDomainMapper.toDomain(dto.getSubject()))
                .teacher(TeacherDomainMapper.toDomain(dto.getTeacher()))
                .dayOfWeek(dto.getDayOfWeek())
                .timeSlot(dto.getTimeSlot())
                .schoolYear(dto.getSchoolYear())
                .build();
    }

    public static List<LessonDomainModel> toDomainList(List<LessonDTO> dtos) {
        if (dtos == null) return null;
        List<LessonDomainModel> domains = new ArrayList<>();
        for (LessonDTO dto : dtos) {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public static LessonDTO toDTO(LessonDomainModel domain) {
        if (domain == null) return null;
        LessonDTO dto = new LessonDTO();
        dto.setId(domain.getId());
        dto.setSubject(SubjectDomainMapper.toDTO(domain.getSubject()));
        dto.setTeacher(TeacherDomainMapper.toDTO(domain.getTeacher()));
        dto.setDayOfWeek(domain.getDayOfWeek());
        dto.setTimeSlot(domain.getTimeSlot());
        dto.setSchoolYear(domain.getSchoolYear());
        return dto;
    }
}
