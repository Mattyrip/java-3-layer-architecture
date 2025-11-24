package DataAccess.Connectors;

import DAO.Interface.*;
import DAO.Sql.*;
import DataAccess.DAO.Interface.*;
import DataAccess.DAO.Sql.*;

public class SqlConnector implements IDataConnector {

    //private Connection connection;

    @Override
    public void open() {
        // initialize database connection here
        // this.connection = DriverManager.getConnection(...);
    }

    @Override
    public IStudentDAO getStudentDAO() {
        return new StudentSqlDAO();
    }

    @Override
    public ITeacherDAO getTeacherDAO() {
        return new TeacherSqlDAO();
    }

    @Override
    public ISubjectDAO getSubjectDAO() {
        return new SubjectSqlDAO();
    }

    @Override
    public ILessonDAO getLessonDAO() {
        return new LessonSqlDAO();
    }

    @Override
    public IAbsenceDAO getAbsenceDAO() {
        return new AbsenceSqlDAO();
    }

    @Override
    public IEnrollmentDAO getEnrollmentDAO() {
        return new EnrollmentSqlDAO();
    }
}
