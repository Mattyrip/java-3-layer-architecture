package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.ILessonDAO;
import DataAccess.Mappers.Text.LessonTextMapper;
import DataAccess.Models.LessonDTO;
import DataAccess.GlobalConfig;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class LessonTextDAO implements ILessonDAO {

    private final Path filePath;
    private final LessonTextMapper mapper = new LessonTextMapper();

    public LessonTextDAO() {
        filePath = Path.of(GlobalConfig.getFilePath(), "lessons.txt");

        try {
            Files.createDirectories(filePath.getParent());
            if (!Files.exists(filePath)) Files.createFile(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Failed to initialize lesson text file", e);
        }
    }

    @Override
    public List<LessonDTO> getAllLessons() {
        List<LessonDTO> list = new ArrayList<>();

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = br.readLine()) != null) {
                LessonDTO dto = mapper.fromLine(line);
                if (dto != null) list.add(dto);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read lessons", e);
        }

        return list;
    }

    @Override
    public void saveLesson(LessonDTO lesson) {

        lesson.setId(getNextId());

        try (BufferedWriter bw = Files.newBufferedWriter(
                filePath, StandardOpenOption.APPEND)) {

            bw.write(mapper.toLine(lesson));
            bw.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Failed to save lesson", e);
        }
    }

    private long getNextId() {
        long max = 0;

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;
            while ((line = br.readLine()) != null) {
                LessonDTO dto = mapper.fromLine(line);
                if (dto != null && dto.getId() > max)
                    max = dto.getId();
            }
        } catch (IOException e) {
            throw new RuntimeException("Cannot generate next lesson id", e);
        }

        return max + 1;
    }

    @Override
    public List<LessonDTO> getLessonsByYear(String year) {
        List<LessonDTO> list = new ArrayList<>();

        for (LessonDTO dto : getAllLessons()) {
            if (dto.getSchoolYear().equals(year)) list.add(dto);
        }

        return list;
    }

    @Override
    public List<LessonDTO> getLessonsByTeacher(Long teacherId) {
        List<LessonDTO> list = new ArrayList<>();

        for (LessonDTO dto : getAllLessons()) {
            if (dto.getTeacher() != null && dto.getTeacher().getId().equals(teacherId)) {
                list.add(dto);
            }
        }

        return list;
    }

}
