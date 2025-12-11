package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.TeacherDTO;
import Domain.Mappers.TeacherDomainMapper;
import Domain.Models.TeacherDomainModel;
import Domain.Services.Utils.LoginGenerator;
import Domain.Services.Utils.PasswordService;

import java.util.List;

public class TeacherService {

    public static List<TeacherDomainModel> getAllTeachers() {
        GlobalConfig.connector.open();
        List<TeacherDTO> teachers = GlobalConfig.connector.getTeacherDAO().getAllTeachers();
        return TeacherDomainMapper.toDomainList(teachers);
    }

    public static void addTeacher(TeacherDomainModel teacher, String rawPassword) {
        GlobalConfig.connector.open();

        boolean exists = GlobalConfig.connector
                .getTeacherDAO()
                .loginExists(teacher.getLogin());
        if (exists) {
            System.out.println("Teacher already exists");
            return;
        }

        String passwordHash = PasswordService.hashPassword(rawPassword);
        TeacherDTO teacherDTO = TeacherDomainMapper.toDTO(teacher);
        teacherDTO.setPasswordHash(passwordHash);
        System.out.println(teacherDTO);

        GlobalConfig.connector.getTeacherDAO().saveTeacher(teacherDTO);

    }

    private static String findAvailableLogin(String prefix) {
        int number = 1;
        while (true) {
            String candidate = prefix + number;
            boolean exists = GlobalConfig.connector
                    .getTeacherDAO()
                    .loginExists(candidate);

            if (!exists) {
                return candidate;
            }
            number++;
        }
    }
}
