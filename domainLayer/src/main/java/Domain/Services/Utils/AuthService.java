package Domain.Services.Utils;

import DataAccess.GlobalConfig;
import DataAccess.Models.TeacherDTO;
import Domain.Mappers.TeacherDomainMapper;
import Domain.Models.TeacherDomainModel;

public class AuthService {

    public static TeacherDomainModel login(String login, String password) {
        GlobalConfig.connector.open();

        TeacherDTO dto = GlobalConfig.connector.getTeacherDAO().getByLogin(login);

        if (dto == null) return null;

        boolean ok = PasswordService.verifyPassword(password, dto.getPasswordHash());
        if (!ok) return null;

        return TeacherDomainMapper.toDomain(dto);
    }
}
