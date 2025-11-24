package DataAccess.Connectors;

import DAO.Interface.*;
import DataAccess.DAO.Interface.*;

public interface IDataConnector {

    void open();

    IStudentDAO getStudentDAO();
    ITeacherDAO getTeacherDAO();
    ISubjectDAO getSubjectDAO();
    ILessonDAO getLessonDAO();
    IAbsenceDAO getAbsenceDAO();
    IEnrollmentDAO getEnrollmentDAO(); // optional, if you use enrollment
}
