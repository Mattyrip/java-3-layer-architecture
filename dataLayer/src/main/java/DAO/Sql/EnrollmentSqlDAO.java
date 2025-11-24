package DAO.Sql;

import DAO.Interface.IEnrollmentDAO;
import DAO.Interface.ISubjectDAO;
import Models.EnrollmentDTO;
import Models.SubjectDTO;

import java.util.List;

public class EnrollmentSqlDAO implements IEnrollmentDAO {

    @Override
    public List<EnrollmentDTO> getAllEnrollments() {
        return List.of();
    }

    @Override
    public void saveEnrollment(EnrollmentDTO enrollment) {

    }
}
