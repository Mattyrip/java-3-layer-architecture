package Domain.Mappers;

import DataAccess.Models.StudentDTO;
import Domain.Models.StudentDomainModel;

import java.util.ArrayList;
import java.util.List;

public class StudentDomainMapper {

    public static StudentDomainModel toDomain(StudentDTO dto) {
        if (dto == null) return null;
        return StudentDomainModel.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .build();
    }

    public static List<StudentDomainModel> toDomainList(List<StudentDTO> dtos){
        if (dtos == null) return null;
        List<StudentDomainModel> domains = new ArrayList<>();
        for (StudentDTO dto : dtos) {
            domains.add(toDomain(dto));
        }
        return domains;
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
