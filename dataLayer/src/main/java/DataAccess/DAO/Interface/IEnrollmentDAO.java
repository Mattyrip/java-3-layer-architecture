package DataAccess.DAO.Interface;

import DataAccess.Models.EnrollmentDTO;

import java.util.List;

public interface IEnrollmentDAO {
    List<EnrollmentDTO> getAllEnrollments();
    void saveEnrollment(EnrollmentDTO enrollment);
}
