package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.EnrollmentDTO;
import Domain.Mappers.EnrollmentDomainMapper;
import Domain.Models.EnrollmentDomainModel;

import java.util.List;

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
}
