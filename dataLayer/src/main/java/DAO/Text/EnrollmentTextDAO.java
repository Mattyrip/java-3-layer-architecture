package DAO.Text;

import DAO.Interface.IEnrollmentDAO;
import Models.EnrollmentDTO;

import java.util.List;

public class EnrollmentTextDAO implements IEnrollmentDAO {
    @Override
    public List<EnrollmentDTO> getAllEnrollments() {
        return List.of();
    }

    @Override
    public void saveEnrollment(EnrollmentDTO enrollment) {

    }
}
