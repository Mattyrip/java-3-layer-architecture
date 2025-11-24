package Domain.Mappers;

import DataAccess.Models.EnrollmentDTO;
import Domain.Models.EnrollmentDomainModel;

import java.util.ArrayList;
import java.util.List;

public class EnrollmentDomainMapper {

    public static EnrollmentDomainModel toDomain(EnrollmentDTO dto) {
        if (dto == null) return null;
        return EnrollmentDomainModel.builder()
                .id(dto.getId())
                .student(StudentDomainMapper.toDomain(dto.getStudent()))
                .lesson(LessonDomainMapper.toDomain(dto.getLesson()))
                .build();
    }

    public static List<EnrollmentDomainModel> toDomainList(List<EnrollmentDTO> dtos) {
        if (dtos == null) return null;
        List<EnrollmentDomainModel> domains = new ArrayList<>();
        for (EnrollmentDTO dto : dtos) {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public static EnrollmentDTO toDTO(EnrollmentDomainModel domain) {
        if (domain == null) return null;
        EnrollmentDTO dto = new EnrollmentDTO();
        dto.setId(domain.getId());
        dto.setStudent(StudentDomainMapper.toDTO(domain.getStudent()));
        dto.setLesson(LessonDomainMapper.toDTO(domain.getLesson()));
        return dto;
    }
}
