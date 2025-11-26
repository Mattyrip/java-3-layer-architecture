package Presentation.Controllers;



import Domain.Models.TeacherDomainModel;
import Domain.Services.TeacherService;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.List;

public class MainViewController {


    @FXML
    private void initialize() {

    }

    // You can also define methods for FXML buttons
    @FXML
    private void handleButtonClick() {
        List<TeacherDomainModel> teachers = TeacherService.getAllTeachers();
        for (TeacherDomainModel teacher : teachers) {
            System.out.println(teacher);
        }
    }
}
