package Domain.Mappers;

import DataAccess.Models.SubjectDTO;
import Domain.Models.SubjectDomainModel;

import java.util.ArrayList;
import java.util.List;

public class SubjectDomainMapper {

    public static SubjectDomainModel toDomain(SubjectDTO dto) {
        if (dto == null) return null;
        return SubjectDomainModel.builder()
                .id(dto.getId())
                .name(dto.getName())
                .build();
    }

    public static List<SubjectDomainModel> toDomainList(List<SubjectDTO> dtos) {
        if (dtos == null) return null;
        List<SubjectDomainModel> domains = new ArrayList<>();
        for (SubjectDTO dto : dtos) {
            domains.add(toDomain(dto));
        }
        return domains;
    }

    public static SubjectDTO toDTO(SubjectDomainModel domain) {
        if (domain == null) return null;
        SubjectDTO dto = new SubjectDTO();
        dto.setId(domain.getId());
        dto.setName(domain.getName());
        return dto;
    }
}
