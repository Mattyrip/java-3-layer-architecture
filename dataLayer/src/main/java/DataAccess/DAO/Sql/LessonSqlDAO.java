package DataAccess.DAO.Sql;

import DataAccess.DAO.Interface.ILessonDAO;
import DataAccess.Mappers.Data.LessonDataMapper;
import DataAccess.Models.LessonDTO;
import lombok.RequiredArgsConstructor;

import java.sql.*;
import java.util.List;

@RequiredArgsConstructor
public class LessonSqlDAO implements ILessonDAO {

    private final Connection connection;

    @Override
    public List<LessonDTO> getAllLessons() {
        String sql = """
            SELECT
                L.ID,
                L.DAY_OF_WEEK,
                L.TIME_SLOT,
                L.SCHOOL_YEAR,
                S.ID AS SUBJECT_ID,
                S.NAME AS SUBJECT_NAME,
                T.ID AS TEACHER_ID,
                T.FIRST_NAME AS TEACHER_FIRST,
                T.LAST_NAME AS TEACHER_LAST
            FROM LESSON L
            JOIN SUBJECT S ON L.SUBJECT_ID = S.ID
            JOIN TEACHER T ON L.TEACHER_ID = T.ID
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            LessonDataMapper mapper = new LessonDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Failed to load lessons", e);
        }
    }

    @Override
    public void saveLesson(LessonDTO lesson) {
        String sql = """
            INSERT INTO LESSON (SUBJECT_ID, TEACHER_ID, DAY_OF_WEEK, TIME_SLOT, SCHOOL_YEAR)
            VALUES (?, ?, ?, ?, ?)
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, lesson.getSubject().getId());
            stmt.setLong(2, lesson.getTeacher().getId());
            stmt.setString(3, lesson.getDayOfWeek().name());
            stmt.setInt(4, lesson.getTimeSlot());
            stmt.setString(5, lesson.getSchoolYear());

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException("Failed to save lesson", e);
        }
    }

    @Override
    public List<LessonDTO> getLessonsByYear(String year) {
        String sql = """
            SELECT
                L.ID,
                L.DAY_OF_WEEK,
                L.TIME_SLOT,
                L.SCHOOL_YEAR,
                S.ID AS SUBJECT_ID,
                S.NAME AS SUBJECT_NAME,
                T.ID AS TEACHER_ID,
                T.FIRST_NAME AS TEACHER_FIRST,
                T.LAST_NAME AS TEACHER_LAST
            FROM LESSON L
            JOIN SUBJECT S ON L.SUBJECT_ID = S.ID
            JOIN TEACHER T ON L.TEACHER_ID = T.ID
            WHERE L.SCHOOL_YEAR = ?
        """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setString(1, year);
            ResultSet rs = stmt.executeQuery();

            LessonDataMapper mapper = new LessonDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Error loading lessons for year " + year, e);
        }
    }

    @Override
    public List<LessonDTO> getLessonsByTeacher(Long teacherId) {
        String sql = """
        SELECT
            L.ID,
            L.DAY_OF_WEEK,
            L.TIME_SLOT,
            L.SCHOOL_YEAR,
            S.ID AS SUBJECT_ID,
            S.NAME AS SUBJECT_NAME,
            T.ID AS TEACHER_ID,
            T.FIRST_NAME AS TEACHER_FIRST,
            T.LAST_NAME AS TEACHER_LAST
        FROM LESSON L
        JOIN SUBJECT S ON L.SUBJECT_ID = S.ID
        JOIN TEACHER T ON L.TEACHER_ID = T.ID
        WHERE L.TEACHER_ID = ?
    """;

        try (PreparedStatement stmt = connection.prepareStatement(sql)) {

            stmt.setLong(1, teacherId);
            ResultSet rs = stmt.executeQuery();

            LessonDataMapper mapper = new LessonDataMapper();
            return mapper.toDTOList(rs);

        } catch (SQLException e) {
            throw new RuntimeException("Error loading lessons for teacher " + teacherId, e);
        }
    }


}
