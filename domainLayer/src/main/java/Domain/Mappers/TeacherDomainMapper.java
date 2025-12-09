package Domain.Mappers;

import DataAccess.Models.TeacherDTO;
import Domain.Models.TeacherDomainModel;

import java.util.ArrayList;
import java.util.List;

public class TeacherDomainMapper {

    public static TeacherDomainModel toDomain(TeacherDTO dto) {
        if (dto == null) return null;
        return TeacherDomainModel.builder()
                .id(dto.getId())
                .firstName(dto.getFirstName())
                .lastName(dto.getLastName())
                .login(dto.getLogin())
                .build();
    }

    public static List<TeacherDomainModel> toDomainList(List<TeacherDTO> dtos) {
        if (dtos == null) return null;
        List<TeacherDomainModel> domains = new ArrayList<>();
        for (TeacherDTO dto : dtos) {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public static TeacherDTO toDTO(TeacherDomainModel domain) {
        if (domain == null) return null;
        TeacherDTO dto = new TeacherDTO();
        dto.setId(domain.getId());
        dto.setFirstName(domain.getFirstName());
        dto.setLastName(domain.getLastName());
        dto.setLogin(domain.getLogin());
        return dto;
    }
}
