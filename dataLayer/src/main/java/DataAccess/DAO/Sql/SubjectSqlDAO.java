package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.ISubjectDAO;
import DataAccess.Models.SubjectDTO;
import lombok.RequiredArgsConstructor;

import java.sql.Connection;
import java.util.List;

@RequiredArgsConstructor
public class SubjectSqlDAO implements ISubjectDAO {
    private final Connection connection;

    @Override
    public List<SubjectDTO> getAllSubjects() {
        return List.of();
    }

    @Override
    public void saveSubject(SubjectDTO subject) {

    }
}
