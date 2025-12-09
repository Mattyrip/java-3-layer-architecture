package Presentation.Controllers;

import Presentation.App;
import Presentation.SceneManager;
import Domain.Models.TeacherDomainModel;
import Domain.Services.Utils.AuthService;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class LoginController {

    @FXML
    private TextField loginTextField;

    @FXML
    private PasswordField passwordTextField;

    @FXML
    private Label messageLabel;

    private final SceneManager scenes = App.sceneManager;

    @FXML
    private void handleLogin() {
        String login = loginTextField.getText();
        String password = passwordTextField.getText();

        TeacherDomainModel teacher = AuthService.login(login, password);
        if (teacher == null) {
            messageLabel.setText("Invalid login or password.");
            return;
        }

        // Navigate
        scenes.show("teacher-view.fxml");

        // Pass data
        TeacherViewController controller = scenes.getController("teacher-view.fxml");
        controller.setTeacher(teacher);
    }

    @FXML
    private void handleAdmin() {
        scenes.show("main-view.fxml");
    }
}
