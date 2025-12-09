package DataAccess.Mappers.Text;

import DataAccess.Models.StudentDTO;

public class StudentTextMapper {

    // id;firstName;lastName
    public String toLine(StudentDTO dto) {
        return dto.getId() + ";" +
                dto.getFirstName() + ";" +
                dto.getLastName();
    }

    public StudentDTO fromLine(String line) {
        try {
            String[] p = line.split(";");
            if (p.length != 3) return null;

            StudentDTO dto = new StudentDTO();
            dto.setId(Long.parseLong(p[0]));
            dto.setFirstName(p[1]);
            dto.setLastName(p[2]);

            return dto;
        } catch (Exception ex) {
            return null;
        }
    }
}
