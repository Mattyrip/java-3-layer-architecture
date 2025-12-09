package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.IStudentDAO;
import DataAccess.Mappers.Text.StudentTextMapper;
import DataAccess.Models.StudentDTO;
import DataAccess.GlobalConfig;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class StudentTextDAO implements IStudentDAO {

    private final Path filePath;
    private final StudentTextMapper mapper = new StudentTextMapper();

    public StudentTextDAO() {
        filePath = Path.of(GlobalConfig.getFilePath(), "students.txt");

        try {
            Files.createDirectories(filePath.getParent());
            if (!Files.exists(filePath)) Files.createFile(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize student text file", e);
        }
    }

    @Override
    public List<StudentDTO> getAllStudents() {
        List<StudentDTO> list = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = br.readLine()) != null) {
                StudentDTO dto = mapper.fromLine(line);
                if (dto != null) list.add(dto);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read students", e);
        }

        return list;
    }

    @Override
    public void saveStudent(StudentDTO student) {

        student.setId(getNextId());

        try (BufferedWriter bw = Files.newBufferedWriter(
                filePath, StandardOpenOption.APPEND)) {

            bw.write(mapper.toLine(student));
            bw.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Failed to save student", e);
        }
    }

    private long getNextId() {
        long max = 0;

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = br.readLine()) != null) {
                StudentDTO dto = mapper.fromLine(line);
                if (dto != null && dto.getId() > max)
                    max = dto.getId();
            }

        } catch (IOException e) {
            throw new RuntimeException("Cannot generate next student id", e);
        }

        return max + 1;
    }
}
