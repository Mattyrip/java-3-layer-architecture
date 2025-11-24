package Mappers;


import Models.StudentDTO;
import Models.StudentDomainModel;

public class StudentMapper {

    public static StudentDomainModel toDomain(StudentDTO dto) {
        if (dto == null) return null;
        return StudentDomainModel.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .build();
    }

    public static StudentDTO toDTO(StudentDomainModel domain) {
        if (domain == null) return null;
        StudentDTO dto = new StudentDTO();
        dto.setId(domain.getId());
        dto.setFirstName(domain.getFirstName());
        dto.setLastName(domain.getLastName());
        return dto;
    }
}
