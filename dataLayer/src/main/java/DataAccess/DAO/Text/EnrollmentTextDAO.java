package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.IEnrollmentDAO;
import DataAccess.Models.EnrollmentDTO;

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
