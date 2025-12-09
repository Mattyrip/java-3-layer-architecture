package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.StudentDTO;
import Domain.Mappers.StudentDomainMapper;
import Domain.Models.StudentDomainModel;

import java.util.List;

public class StudentService {

    public static List<StudentDomainModel> getAllStudents() {
        GlobalConfig.connector.open();
        List<StudentDTO> students = GlobalConfig.connector.getStudentDAO().getAllStudents();
        return StudentDomainMapper.toDomainList(students);
    }

    public static void addStudent(StudentDomainModel student) {
        GlobalConfig.connector.open();
        StudentDTO dto = StudentDomainMapper.toDTO(student);
        GlobalConfig.connector.getStudentDAO().saveStudent(dto);
    }
}
