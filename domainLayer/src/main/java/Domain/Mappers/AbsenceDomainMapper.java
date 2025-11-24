package Domain.Mappers;

import DataAccess.Models.AbsenceDTO;
import Domain.Models.AbsenceDomainModel;

import java.util.ArrayList;
import java.util.List;

public class AbsenceDomainMapper {

    public static AbsenceDomainModel toDomain(AbsenceDTO dto) {
        if (dto == null) return null;
        return AbsenceDomainModel.builder()
                .id(dto.getId())
                .student(StudentDomainMapper.toDomain(dto.getStudent()))
                .lesson(LessonDomainMapper.toDomain(dto.getLesson()))
                .date(dto.getDate())
                .build();
    }

    public static List<AbsenceDomainModel> toDomainList(List<AbsenceDTO> dtos) {
        if (dtos == null) return null;
        List<AbsenceDomainModel> domains = new ArrayList<>();
        for (AbsenceDTO dto : dtos) {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public static AbsenceDTO toDTO(AbsenceDomainModel domain) {
        if (domain == null) return null;
        AbsenceDTO dto = new AbsenceDTO();
        dto.setId(domain.getId());
        dto.setStudent(StudentDomainMapper.toDTO(domain.getStudent()));
        dto.setLesson(LessonDomainMapper.toDTO(domain.getLesson()));
        dto.setDate(domain.getDate());
        return dto;
    }
}
