package DataAccess.DAO.Text;

import DataAccess.DAO.Interface.IEnrollmentDAO;
import DataAccess.Mappers.Text.EnrollmentTextMapper;
import DataAccess.Models.EnrollmentDTO;
import DataAccess.GlobalConfig;

import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class EnrollmentTextDAO implements IEnrollmentDAO {

    private final Path filePath;
    private final EnrollmentTextMapper mapper = new EnrollmentTextMapper();

    public EnrollmentTextDAO() {
        this.filePath = Path.of(GlobalConfig.getFilePath(), "enrollments.txt");

        try {
            Files.createDirectories(filePath.getParent());
            if (!Files.exists(filePath)) Files.createFile(filePath);
        } catch (IOException e) {
            throw new RuntimeException("Unable to initialize enrollment text file", e);
        }
    }

    @Override
    public List<EnrollmentDTO> getAllEnrollments() {
        List<EnrollmentDTO> list = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = reader.readLine()) != null) {
                EnrollmentDTO dto = mapper.fromLine(line);
                if (dto != null) list.add(dto);
            }

        } catch (IOException e) {
            throw new RuntimeException("Failed to read enrollments", e);
        }

        return list;
    }

    @Override
    public void saveEnrollment(EnrollmentDTO enrollment) {

        enrollment.setId(getNextId());

        try (BufferedWriter writer = Files.newBufferedWriter(
                filePath, StandardOpenOption.APPEND)) {

            writer.write(mapper.toLine(enrollment));
            writer.newLine();

        } catch (IOException e) {
            throw new RuntimeException("Failed to save enrollment", e);
        }
    }

    private long getNextId() {
        long max = 0;

        try (BufferedReader br = Files.newBufferedReader(filePath)) {
            String line;

            while ((line = br.readLine()) != null) {
                EnrollmentDTO dto = mapper.fromLine(line);
                if (dto != null && dto.getId() > max)
                    max = dto.getId();
            }

        } catch (IOException e) {
            throw new RuntimeException("Cannot generate next enrollment id", e);
        }

        return max + 1;
    }
}
