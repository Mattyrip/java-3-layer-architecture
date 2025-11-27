package Presentation.Controllers;

import Domain.Models.TeacherDomainModel;
import Domain.Services.TeacherService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import java.util.List;

public class MainViewController {

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private ListView<TeacherDomainModel> teacherListView;

    private ObservableList<TeacherDomainModel> teacherData = FXCollections.observableArrayList();

    /**
     * Called to initialize a controller after its root element has been completely processed.
     */
    @FXML
    private void initialize() {
        // Link the ObservableList to the ListView
        teacherListView.setItems(teacherData);

        // Load existing teachers on startup
        loadTeachers();
    }

    /**
     * Fetches all teachers from the service and updates the ListView.
     */
    private void loadTeachers() {
        List<TeacherDomainModel> teachers = TeacherService.getAllTeachers();
        teacherData.clear(); // Clear old data
        teacherData.addAll(teachers); // Add new data
    }

    /**
     * Handles the 'Add Teacher' button click event.
     */
    @FXML
    private void handleAddTeacher() {
        String firstName = firstNameField.getText();
        String lastName = lastNameField.getText();

        // Basic validation
        if (firstName.isEmpty() || lastName.isEmpty()) {
            System.err.println("First name and Last name cannot be empty.");
            return;
        }

        // 1. Create the new TeacherDomainModel (ID is typically null/0 before insertion)
        TeacherDomainModel newTeacher = TeacherDomainModel.builder()
                .firstName(firstName)
                .lastName(lastName)
                .build();

        // 2. Add the teacher using the service
        TeacherService.addTeacher(newTeacher);

        // 3. Clear the form fields
        firstNameField.clear();
        lastNameField.clear();

        // 4. Reload the list to show the newly added teacher
        loadTeachers();
    }
}