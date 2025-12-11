package Presentation.Controllers;

import Domain.Models.LessonDomainModel;
import Domain.Models.StudentDomainModel;
import Domain.Models.TeacherDomainModel;
import Domain.Services.AbsenceService;
import Domain.Services.EnrollmentService;
import Domain.Services.LessonService;
import Presentation.Utils.ComboBoxCellFactory;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.Callback;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.List;

public class TeacherViewController {

    @FXML
    private Label teacherLabel;

    @FXML
    private ComboBox<LessonDomainModel> lessonCombo;

    @FXML
    private ComboBox<StudentDomainModel> studentCombo;

    @FXML
    private DatePicker lessonDatePicker;

    @FXML
    private Button markAbsentBtn;

    @FXML
    private Label statusLabel;

    private TeacherDomainModel currentTeacher;

    public void setTeacher(TeacherDomainModel teacher) {
        this.currentTeacher = teacher;
        teacherLabel.setText("Logged in: " + teacher.getFirstName() + " " + teacher.getLastName());
        loadTeacherLessons();
        setupListeners();
        setupCellFactories();
    }

    private void loadTeacherLessons() {
        List<LessonDomainModel> lessons =
                LessonService.getLessonsForTeacher(currentTeacher.getId());

        lessonCombo.getItems().setAll(lessons);
    }

    private void setupListeners() {

        lessonCombo.valueProperty().addListener((obs, oldVal, selectedLesson) -> {
            if (selectedLesson != null) {
                loadStudentsForLesson(selectedLesson.getId());
                statusLabel.setText("");
            }
        });

        markAbsentBtn.setOnAction(e -> markAbsent());
    }

    private void loadStudentsForLesson(Long lessonId) {
        List<StudentDomainModel> students =
                EnrollmentService.getStudentsForLesson(lessonId);

        studentCombo.getItems().setAll(students);
    }

    private void markAbsent() {
        LessonDomainModel lesson = lessonCombo.getValue();
        StudentDomainModel student = studentCombo.getValue();
        LocalDate date = lessonDatePicker.getValue();

        if (lesson == null || student == null || date == null) {
            statusLabel.setText("Please select lesson, student, and date.");
            return;
        }

        // Validate date matches lesson day
        DayOfWeek required = lesson.getDayOfWeek();
        if (date.getDayOfWeek() != required) {
            statusLabel.setText("Date must fall on a " + required);
            return;
        }

        AbsenceService.markAbsent(student, lesson, date);

        statusLabel.setText("Absence recorded.");
    }

    private void setupCellFactories() {


        Callback<ListView<LessonDomainModel>, ListCell<LessonDomainModel>> lessonFactory =
                ComboBoxCellFactory.createLessonCellFactory();

        lessonCombo.setCellFactory(lessonFactory);
        lessonCombo.setButtonCell(lessonFactory.call(null));

        Callback<ListView<StudentDomainModel>, ListCell<StudentDomainModel>> studentFactory =
                ComboBoxCellFactory.createStudentCellFactory();

        studentCombo.setCellFactory(studentFactory);
        studentCombo.setButtonCell(studentFactory.call(null));
    }
}
