package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.ISubjectDAO;
import DataAccess.Models.SubjectDTO;

import java.util.List;

public class SubjectTextDAO implements ISubjectDAO {
    @Override
    public List<SubjectDTO> getAllSubjects() {
        return List.of();
    }

    @Override
    public void saveSubject(SubjectDTO subject) {

    }
}
