package DAO.Interface;

import Models.EnrollmentDTO;

import java.util.List;

public interface IEnrollmentDAO {
    List<EnrollmentDTO> getAllEnrollments();
    void saveEnrollment(EnrollmentDTO enrollment);
}
