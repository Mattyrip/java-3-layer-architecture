package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.ISubjectDAO;
import DataAccess.Mappers.Text.SubjectTextMapper;
import DataAccess.Models.SubjectDTO;
import DataAccess.GlobalConfig;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class SubjectTextDAO implements ISubjectDAO {

    private final Path filePath;
    private final SubjectTextMapper mapper = new SubjectTextMapper();

    public SubjectTextDAO() {
        filePath = Path.of(GlobalConfig.getFilePath(), "subjects.txt");

        try {
            Files.createDirectories(filePath.getParent());
            if (!Files.exists(filePath)) Files.createFile(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize subject text file", e);
        }
    }

    @Override
    public List<SubjectDTO> getAllSubjects() {
        List<SubjectDTO> list = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                SubjectDTO dto = mapper.fromLine(line);
                if (dto != null) list.add(dto);
            }
        } catch (IOException e) {
            throw new RuntimeException("Failed to read subjects", e);
        }

        return list;
    }

    @Override
    public void saveSubject(SubjectDTO subject) {

        subject.setId(getNextId());

        try (BufferedWriter bw = Files.newBufferedWriter(
                filePath, StandardOpenOption.APPEND)) {

            bw.write(mapper.toLine(subject));
            bw.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Failed to save subject", e);
        }
    }


    private long getNextId() {
        long max = 0;

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                SubjectDTO dto = mapper.fromLine(line);
                if (dto != null && dto.getId() > max) {
                    max = dto.getId();
                }
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        return max + 1;
    }

}
