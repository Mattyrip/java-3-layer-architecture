package Domain.Services;

import DataAccess.GlobalConfig;
import DataAccess.Models.SubjectDTO;
import Domain.Mappers.SubjectDomainMapper;
import Domain.Models.SubjectDomainModel;

import java.util.List;

public class SubjectService {

    public static List<SubjectDomainModel> getAllSubjects() {
        GlobalConfig.connector.open();
        List<SubjectDTO> subjects = GlobalConfig.connector.getSubjectDAO().getAllSubjects();
        return SubjectDomainMapper.toDomainList(subjects);
    }

    public static void addSubject(SubjectDomainModel subject) {
        GlobalConfig.connector.open();

        SubjectDTO dto = SubjectDomainMapper.toDTO(subject);
        GlobalConfig.connector.getSubjectDAO().saveSubject(dto);
    }
}
