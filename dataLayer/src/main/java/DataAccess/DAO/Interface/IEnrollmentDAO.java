package DataAccess.DAO.Interface;

import DataAccess.Models.EnrollmentDTO;
import DataAccess.Models.StudentDTO;

import java.util.List;

public interface IEnrollmentDAO {
    List<EnrollmentDTO> getAllEnrollments();
    void saveEnrollment(EnrollmentDTO enrollment);
    List<StudentDTO> getStudentsForLesson(long lessonId);
    List<EnrollmentDTO> getEnrollmentsByLesson(Long lessonId);


}
