package DataAccess.Connectors;

import DataAccess.DAO.Interface.*;
import DataAccess.DAO.Sql.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class SqlConnector implements IDataConnector {

    private static final String URL = "jdbc:oracle:thin:@localhost:1521/FREEPDB1";
    private static final String USER = "VIS";
    private static final String PASSWORD = "polivka";

    private Connection connection;

    @Override
    public void open() {
        try {
            this.connection = DriverManager.getConnection(URL,USER,PASSWORD);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public IStudentDAO getStudentDAO() {
        return new StudentSqlDAO(connection);
    }

    @Override
    public ITeacherDAO getTeacherDAO() {
        return new TeacherSqlDAO(connection);
    }

    @Override
    public ISubjectDAO getSubjectDAO() {
        return new SubjectSqlDAO(connection);
    }

    @Override
    public ILessonDAO getLessonDAO() {
        return new LessonSqlDAO(connection);
    }

    @Override
    public IAbsenceDAO getAbsenceDAO() {
        return new AbsenceSqlDAO();
    }

    @Override
    public IEnrollmentDAO getEnrollmentDAO() {
        return new EnrollmentSqlDAO(connection);
    }
}
