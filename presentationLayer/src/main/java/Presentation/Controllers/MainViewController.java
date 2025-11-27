package Presentation.Controllers;

import Domain.Models.*;
import Domain.Services.*;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.DayOfWeek;
import java.util.List;

public class MainViewController {

    // ---------- TEACHERS ----------
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private ListView<TeacherDomainModel> teacherListView;
    private ObservableList<TeacherDomainModel> teacherData = FXCollections.observableArrayList();

    // ---------- SUBJECTS ----------
    @FXML private TextField subjectNameField;
    @FXML private ListView<SubjectDomainModel> subjectListView;
    private ObservableList<SubjectDomainModel> subjectData = FXCollections.observableArrayList();

    // ---------- LESSONS ----------
    @FXML private ComboBox<SubjectDomainModel> lessonSubjectCombo;
    @FXML private ComboBox<TeacherDomainModel> lessonTeacherCombo;
    @FXML private ChoiceBox<DayOfWeek> lessonDayChoice;
    @FXML private TextField lessonTimeSlotField;
    @FXML private TextField lessonSchoolYearField;
    @FXML private ListView<LessonDomainModel> lessonListView;

    private ObservableList<LessonDomainModel> lessonData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {

        // ---------- TEACHERS ----------
        teacherListView.setItems(teacherData);
        loadTeachers();

        // ---------- SUBJECTS ----------
        subjectListView.setItems(subjectData);
        loadSubjects();

        // ---------- LESSONS ----------
        lessonListView.setItems(lessonData);

        lessonDayChoice.getItems().addAll(DayOfWeek.values());

        loadLessons();          // load existing lessons
        loadLessonSelectors();  // populate combo boxes
    }

    // ---------------- TEACHERS ----------------
    private void loadTeachers() {
        teacherData.setAll(TeacherService.getAllTeachers());
    }

    @FXML
    private void handleAddTeacher() {
        if (firstNameField.getText().isEmpty() || lastNameField.getText().isEmpty()) return;

        TeacherService.addTeacher(TeacherDomainModel.builder()
                .firstName(firstNameField.getText())
                .lastName(lastNameField.getText())
                .build());

        firstNameField.clear();
        lastNameField.clear();
        loadTeachers();
        loadLessonSelectors();
    }

    // ---------------- SUBJECTS ----------------
    private void loadSubjects() {
        subjectData.setAll(SubjectService.getAllSubjects());
    }

    @FXML
    private void handleAddSubject() {
        if (subjectNameField.getText().isEmpty()) return;

        SubjectService.addSubject(
                SubjectDomainModel.builder().name(subjectNameField.getText()).build()
        );

        subjectNameField.clear();
        loadSubjects();
        loadLessonSelectors();
    }

    // ---------------- LESSONS ----------------
    private void loadLessonSelectors() {
        lessonTeacherCombo.setItems(teacherData);
        lessonSubjectCombo.setItems(subjectData);
    }

    private void loadLessons() {
        lessonData.setAll(LessonService.getAllLessons());
    }

    @FXML
    private void handleAddLesson() {
        try {
            LessonDomainModel lesson = LessonDomainModel.builder()
                    .teacher(lessonTeacherCombo.getValue())
                    .subject(lessonSubjectCombo.getValue())
                    .dayOfWeek(lessonDayChoice.getValue())
                    .timeSlot(Integer.parseInt(lessonTimeSlotField.getText()))
                    .schoolYear(lessonSchoolYearField.getText())
                    .build();

            LessonService.addLesson(lesson);

            lessonTimeSlotField.clear();
            lessonSchoolYearField.clear();

            loadLessons();

        } catch (Exception ex) {
            System.err.println("Invalid lesson data: " + ex.getMessage());
        }
    }
}
