package org.upjs.ewheel.controllers.login;

import javafx.beans.value.ChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import org.springframework.security.authentication.AccountStatusException;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.context.SecurityContextHolder;
import org.upjs.ewheel.controllers.mainPage.MainPageController;

import java.awt.event.KeyEvent;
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

    private AuthenticationManager authenticationManager;

    public void setAuthenticationManager(AuthenticationManager authenticationManager) {
        this.authenticationManager = authenticationManager;
    }

    @FXML
    void loginAction(ActionEvent event) throws IOException {
        String email = emailField.getText();
        String password = passwordField.getText();

        if (email.isEmpty() || password.isEmpty()) {
            errorMessage.setText("Email alebo heslo sú prázdne!");
        }

        var token = UsernamePasswordAuthenticationToken.unauthenticated(email, password);

        try {
            Authentication authentication = authenticationManager.authenticate(token);
            SecurityContextHolder.getContext().setAuthentication(authentication);
            loadMainPage();
        } catch (BadCredentialsException | AccountStatusException e) {
            errorMessage.setText("Prihlásenie sa nepodarilo. Skontrolujte si zadaný e-mail a heslo. Skúste to znova.");
            errorMessage.setVisible(true);
        }
    }

    @FXML
    void initialize() {
        errorMessage.visibleProperty().set(false);

        //pri neuspesnom prihlaseni a zmene textfieldov sa zmaze erromessage
        ChangeListener<String> listener = (obs, oldVal, newVal) -> {
            errorMessage.setText("");
            errorMessage.setVisible(false);
        };

        emailField.textProperty().addListener(listener);
        passwordField.textProperty().addListener(listener);
    }

    void loadMainPage() throws IOException {
        Stage stage = (Stage) root.getScene().getWindow();
        var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/mainPage.fxml"));
        Parent rootPane = loader.load();
        MainPageController mainController = loader.getController(); // hlavny kontroler appky
        mainController.showDashboard();

        stage.setScene(new Scene(rootPane));
        stage.setMaximized(true);
    }
}
