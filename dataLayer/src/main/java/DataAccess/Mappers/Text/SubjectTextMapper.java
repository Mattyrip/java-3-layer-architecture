package DataAccess.Mappers.Text;

import DataAccess.Models.SubjectDTO;

public class SubjectTextMapper {

    // id;name
    public String toLine(SubjectDTO dto) {
        return dto.getId() + ";" + dto.getName();
    }

    public SubjectDTO fromLine(String line) {
        try {
            String[] p = line.split(";");
            if (p.length != 2) return null;

            SubjectDTO dto = new SubjectDTO();
            dto.setId(Long.parseLong(p[0]));
            dto.setName(p[1]);

            return dto;
        } catch (Exception ex) {
            return null;
        }
    }
}
