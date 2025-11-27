package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.TeacherDTO;
import Domain.Mappers.TeacherDomainMapper;
import Domain.Models.TeacherDomainModel;

import java.util.List;

public class TeacherService {

    public static List<TeacherDomainModel> getAllTeachers() {
        GlobalConfig.connector.open();
        List<TeacherDTO> teachers = GlobalConfig.connector.getTeacherDAO().getAllTeachers();
        return TeacherDomainMapper.toDomainList(teachers);
    }

    public static void addTeacher(TeacherDomainModel teacher) {
        System.out.println(teacher);
        GlobalConfig.connector.open();

        TeacherDTO teacherDTO = TeacherDomainMapper.toDTO(teacher);

        GlobalConfig.connector.getTeacherDAO().saveTeacher(teacherDTO);

    }
}
