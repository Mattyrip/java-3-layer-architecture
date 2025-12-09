package Presentation.Controllers;


import Domain.Models.*;
import Domain.Services.*;
import Domain.Services.Utils.AuthService;
import javafx.collections.*;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.time.DayOfWeek;
import java.util.List;


public class SampleLoginController {
    @FXML
    private TextField loginTextField;
    @FXML
    private TextField passwordTextField;
    @FXML
    private Label teacherInfoLabel;

    @FXML
    private void handleLogin() {
        String login = loginTextField.getText();
        String password = passwordTextField.getText();
        if (login.isEmpty() || password.isEmpty()) {
            return;
        }
        TeacherDomainModel teacher = AuthService.login(login, password);
        if (teacher == null) {
            teacherInfoLabel.setText("Login failed");
        }
        else {
            teacherInfoLabel.setText(teacher.toString());
        }

    }

}
