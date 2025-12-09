package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.EnrollmentDTO;
import Domain.Mappers.EnrollmentDomainMapper;
import Domain.Mappers.StudentDomainMapper;
import Domain.Models.EnrollmentDomainModel;
import Domain.Models.StudentDomainModel;

import java.util.List;
import java.util.stream.Collectors;

public class EnrollmentService {

    public static List<EnrollmentDomainModel> getAllEnrollments() {
        GlobalConfig.connector.open();
        List<EnrollmentDTO> list = GlobalConfig.connector.getEnrollmentDAO().getAllEnrollments();
        return EnrollmentDomainMapper.toDomainList(list);
    }

    public static void addEnrollment(EnrollmentDomainModel enrollment) {
        GlobalConfig.connector.open();
        EnrollmentDTO dto = EnrollmentDomainMapper.toDTO(enrollment);
        GlobalConfig.connector.getEnrollmentDAO().saveEnrollment(dto);
    }

    public static List<StudentDomainModel> getStudentsForLesson(Long lessonId) {
        GlobalConfig.connector.open();
        List<EnrollmentDTO> enrollments =
                GlobalConfig.connector.getEnrollmentDAO().getEnrollmentsByLesson(lessonId);

        return enrollments.stream()
                .map(e -> StudentDomainMapper.toDomain(e.getStudent()))
                .collect(Collectors.toList());
    }
}
