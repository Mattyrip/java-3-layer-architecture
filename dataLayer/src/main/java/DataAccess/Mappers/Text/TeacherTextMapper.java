package DataAccess.Mappers.Text;

import DataAccess.Models.TeacherDTO;

public class TeacherTextMapper {

    // id;firstName;lastName;login;passwordHash
    public String toLine(TeacherDTO dto) {
        return dto.getId() + ";" +
                dto.getFirstName() + ";" +
                dto.getLastName() + ";" +
                dto.getLogin() + ";" +
                dto.getPasswordHash();
    }

    public TeacherDTO fromLine(String line) {
        try {
            String[] p = line.split(";");
            if (p.length != 5) return null;

            TeacherDTO dto = new TeacherDTO();
            dto.setId(Long.parseLong(p[0]));
            dto.setFirstName(p[1]);
            dto.setLastName(p[2]);
            dto.setLogin(p[3]);
            dto.setPasswordHash(p[4]);

            return dto;

        } catch (Exception ex) {
            return null;
        }
    }
}
