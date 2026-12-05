package org.upjs.ewheel.controllers.login;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.upjs.ewheel.DaoFactory;
import org.upjs.ewheel.controllers.mainPage.MainPageController;

import java.io.IOException;

public class LoginController {

    @FXML
    private Button loginButotn;

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label errorMessage;

    @FXML
    private Parent root;

    private Stage stage;

    @FXML
    void loginAction(ActionEvent event) throws UnauthorizedException {
        try  {
            String email = emailField.getText();
            String password = passwordField.getText();

            var token = UsernamePasswordAuthenticationToken.unauthenticated(email, password);

            //var authentication = DaoFactory.INSTANCE.get
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void initialize() {
        stage = (Stage) root.getScene().getWindow();
        errorMessage.visibleProperty().set(false);

    }

    void loadMainPage() throws IOException {
        var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/mainPage.fxml"));
        Parent rootPane = loader.load();
        MainPageController mainController = loader.getController(); // hlavny kontroler appky
        mainController.showDashboard();

        stage.setScene(new Scene(rootPane));
        stage.setMaximized(true);
    }
}
