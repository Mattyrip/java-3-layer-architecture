package Presentation.Controllers;

import Domain.Models.TeacherDomainModel;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class TeacherViewController {

    @FXML
    private Label teacherLabel;

    public void setTeacher(TeacherDomainModel teacher) {
        teacherLabel.setText("Logged in: " + teacher.getFirstName() + " " + teacher.getLastName());
    }
}
