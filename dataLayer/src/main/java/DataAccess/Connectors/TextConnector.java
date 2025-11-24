package DataAccess.Connectors;

import DAO.Interface.*;
import DAO.Text.*;
import DataAccess.DAO.Interface.*;
import DataAccess.DAO.Text.*;

public class TextConnector implements IDataConnector {

    @Override
    public void open() {
        // nothing needed for text files
    }

    @Override
    public IStudentDAO getStudentDAO() {
        return new StudentTextDAO();
    }

    @Override
    public ITeacherDAO getTeacherDAO() {
        return new TeacherTextDAO();
    }

    @Override
    public ISubjectDAO getSubjectDAO() {
        return new SubjectTextDAO();
    }

    @Override
    public ILessonDAO getLessonDAO() {
        return new LessonTextDAO();
    }

    @Override
    public IAbsenceDAO getAbsenceDAO() {
        return new AbsenceTextDAO();
    }

    @Override
    public IEnrollmentDAO getEnrollmentDAO() {
        return new EnrollmentTextDAO();
    }
}
