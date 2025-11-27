package Presentation.Controllers;

import Domain.Models.TeacherDomainModel;
import Domain.Models.SubjectDomainModel;
import Domain.Services.TeacherService;
import Domain.Services.SubjectService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;

import java.util.List;

public class MainViewController {

    // ---- TEACHER FIELDS ----
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private ListView<TeacherDomainModel> teacherListView;

    private ObservableList<TeacherDomainModel> teacherData = FXCollections.observableArrayList();

    // ---- SUBJECT FIELDS ----
    @FXML private TextField subjectNameField;
    @FXML private ListView<SubjectDomainModel> subjectListView;

    private ObservableList<SubjectDomainModel> subjectData = FXCollections.observableArrayList();

    @FXML
    private void initialize() {
        // Teacher list
        teacherListView.setItems(teacherData);
        loadTeachers();

        // Subject list
        subjectListView.setItems(subjectData);
        loadSubjects();
    }

    // ---------------- TEACHERS ----------------
    private void loadTeachers() {
        List<TeacherDomainModel> teachers = TeacherService.getAllTeachers();
        teacherData.setAll(teachers);
    }

    @FXML
    private void handleAddTeacher() {
        String first = firstNameField.getText();
        String last = lastNameField.getText();

        if (first.isEmpty() || last.isEmpty()) {
            System.err.println("First name and Last name cannot be empty.");
            return;
        }

        TeacherDomainModel newTeacher = TeacherDomainModel.builder()
                .firstName(first)
                .lastName(last)
                .build();

        TeacherService.addTeacher(newTeacher);

        firstNameField.clear();
        lastNameField.clear();
        loadTeachers();
    }

    // ---------------- SUBJECTS ----------------
    private void loadSubjects() {
        List<SubjectDomainModel> subjects = SubjectService.getAllSubjects();
        subjectData.setAll(subjects);
    }

    @FXML
    private void handleAddSubject() {
        String name = subjectNameField.getText();

        if (name.isEmpty()) {
            System.err.println("Subject name cannot be empty.");
            return;
        }

        SubjectDomainModel newSubject = SubjectDomainModel.builder()
                .name(name)
                .build();

        SubjectService.addSubject(newSubject);

        subjectNameField.clear();
        loadSubjects();
    }
}
