package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.ITeacherDAO;
import DataAccess.Mappers.Text.TeacherTextMapper;
import DataAccess.Models.TeacherDTO;
import DataAccess.GlobalConfig;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class TeacherTextDAO implements ITeacherDAO {

    private final Path filePath;
    private final TeacherTextMapper mapper = new TeacherTextMapper();

    public TeacherTextDAO() {
        filePath = Path.of(GlobalConfig.getFilePath(), "teachers.txt");

        try {
            Files.createDirectories(filePath.getParent());
            if (!Files.exists(filePath)) Files.createFile(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize teachers text file", e);
        }
    }

    @Override
    public List<TeacherDTO> getAllTeachers() {
        List<TeacherDTO> list = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = br.readLine()) != null) {
                TeacherDTO dto = mapper.fromLine(line);
                if (dto != null) list.add(dto);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read teachers", e);
        }

        return list;
    }

    @Override
    public void saveTeacher(TeacherDTO teacher) {

        teacher.setId(getNextId());

        try (BufferedWriter bw = Files.newBufferedWriter(
                filePath, StandardOpenOption.APPEND)) {

            bw.write(mapper.toLine(teacher));
            bw.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Failed to save teacher", e);
        }
    }

    private long getNextId() {
        long max = 0;

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = br.readLine()) != null) {
                TeacherDTO dto = mapper.fromLine(line);
                if (dto != null && dto.getId() > max)
                    max = dto.getId();
            }

        } catch (IOException e) {
            throw new RuntimeException("Cannot generate next teacher id", e);
        }

        return max + 1;
    }

    @Override
    public boolean loginExists(String login) {
        return getAllTeachers().stream()
                .anyMatch(t -> t.getLogin().equals(login));
    }

    @Override
    public TeacherDTO getByLogin(String login) {
        return getAllTeachers().stream()
                .filter(t -> t.getLogin().equals(login))
                .findFirst()
                .orElse(null);
    }
}
