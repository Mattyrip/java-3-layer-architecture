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
    @FXML
    private TextField firstNameField;
    @FXML
    private TextField lastNameField;
    @FXML
    private TextField loginField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private ListView<TeacherDomainModel> teacherListView;
    private ObservableList<TeacherDomainModel> teacherData = FXCollections.observableArrayList();

    // ---------- SUBJECTS ----------
    @FXML
    private TextField subjectNameField;
    @FXML
    private ListView<SubjectDomainModel> subjectListView;
    private ObservableList<SubjectDomainModel> subjectData = FXCollections.observableArrayList();

    // ---------- LESSONS ----------
    @FXML
    private ComboBox<SubjectDomainModel> lessonSubjectCombo;
    @FXML
    private ComboBox<TeacherDomainModel> lessonTeacherCombo;
    @FXML
    private ChoiceBox<DayOfWeek> lessonDayChoice;
    @FXML
    private TextField lessonTimeSlotField;
    @FXML
    private TextField lessonSchoolYearField;
    @FXML
    private ListView<LessonDomainModel> lessonListView;

    private ObservableList<LessonDomainModel> lessonData = FXCollections.observableArrayList();

    // ---------- STUDENTS ----------
    @FXML
    private TextField studentFirstNameField;
    @FXML
    private TextField studentLastNameField;
    @FXML
    private ListView<StudentDomainModel> studentListView;

    private ObservableList<StudentDomainModel> studentData = FXCollections.observableArrayList();

    // ---------- ENROLLMENT ----------
    @FXML
    private TextField enrollmentYearField;
    @FXML
    private ListView<StudentDomainModel> enrollmentStudentList;
    @FXML
    private ListView<LessonDomainModel> enrollmentLessonList;
    @FXML
    private ListView<EnrollmentDomainModel> enrollmentListView;

    private ObservableList<StudentDomainModel> enrollmentStudentData = FXCollections.observableArrayList();
    private ObservableList<LessonDomainModel> enrollmentLessonData = FXCollections.observableArrayList();
    private ObservableList<EnrollmentDomainModel> enrollmentData = FXCollections.observableArrayList();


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

        loadLessons();
        loadLessonSelectors();

        // ---------- STUDENTS ----------
        studentListView.setItems(studentData);
        loadStudents();

        // ---------- ENROLLMENT ----------
        enrollmentStudentList.setItems(enrollmentStudentData);
        enrollmentLessonList.setItems(enrollmentLessonData);
        enrollmentListView.setItems(enrollmentData);

        loadEnrollmentStudents();
        loadAllEnrollments();


    }

    // ---------------- TEACHERS ----------------
    private void loadTeachers() {
        teacherData.setAll(TeacherService.getAllTeachers());
    }

    @FXML
    private void handleAddTeacher() {
        if (firstNameField.getText().isEmpty() ||
                lastNameField.getText().isEmpty() ||
                passwordField.getText().isEmpty() ||
                loginField.getText().isEmpty()) {
            return;
        }

        TeacherService.addTeacher(TeacherDomainModel.builder()
                .firstName(firstNameField.getText())
                .lastName(lastNameField.getText())
                .login(loginField.getText())
                .build(), passwordField.getText());

        firstNameField.clear();
        lastNameField.clear();
        passwordField.clear();
        loginField.clear();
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

    // ---------------- STUDENTS ----------------
    private void loadStudents() {
        studentData.setAll(StudentService.getAllStudents());
        enrollmentStudentData.setAll(StudentService.getAllStudents());
    }

    @FXML
    private void handleAddStudent() {
        if (studentFirstNameField.getText().isEmpty() ||
                studentLastNameField.getText().isEmpty()) {
            return;
        }

        StudentService.addStudent(
                StudentDomainModel.builder()
                        .firstName(studentFirstNameField.getText())
                        .lastName(studentLastNameField.getText())
                        .build()
        );

        studentFirstNameField.clear();
        studentLastNameField.clear();

        loadStudents();
    }

    //------------------ENROLLMENT-----------------------

    private void loadEnrollmentStudents() {
        enrollmentStudentData.setAll(StudentService.getAllStudents());
    }

    private void loadLessonsForYear(String year) {
        List<LessonDomainModel> filtered = LessonService.getLessonsByYear(year);
        enrollmentLessonData.setAll(filtered);
    }

    private void loadAllEnrollments() {
        enrollmentData.setAll(EnrollmentService.getAllEnrollments());
    }

    @FXML
    private void handleLoadLessonsForYear() {
        if (!enrollmentYearField.getText().isEmpty()) {
            loadLessonsForYear(enrollmentYearField.getText());
        }
    }

    @FXML
    private void handleEnroll() {
        StudentDomainModel student = enrollmentStudentList.getSelectionModel().getSelectedItem();
        LessonDomainModel lesson = enrollmentLessonList.getSelectionModel().getSelectedItem();

        if (student == null || lesson == null) return;

        EnrollmentService.addEnrollment(EnrollmentDomainModel.builder()
                .student(student)
                .lesson(lesson)
                .build()
        );

        loadAllEnrollments();
    }


}
