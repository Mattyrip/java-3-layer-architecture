package Connectors;

import DAO.Interface.*;

public interface IDataConnector {

    void open();

    IStudentDAO getStudentDAO();
    ITeacherDAO getTeacherDAO();
    ISubjectDAO getSubjectDAO();
    ILessonDAO getLessonDAO();
    IAbsenceDAO getAbsenceDAO();
    IEnrollmentDAO getEnrollmentDAO(); // optional, if you use enrollment
}
