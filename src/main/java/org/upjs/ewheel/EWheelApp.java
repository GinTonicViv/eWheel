package org.upjs.ewheel;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.upjs.ewheel.controllers.login.LoginController;
import org.upjs.ewheel.controllers.login.auth.SecurityConfig;

public class EWheelApp extends Application {

    //vyuzivanie tokenu pocas behu apky
    private AnnotationConfigApplicationContext context;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void init() throws Exception {
        context = new AnnotationConfigApplicationContext(SecurityConfig.class);
    }

    @Override
    public void start(Stage primaryStage) throws Exception {
        var loader = new FXMLLoader(getClass().getResource("/org/upjs/ewheel/view/login.fxml"));
        Parent rootPane = loader.load();

        LoginController controller = loader.getController();

        //predanie Atuhentification manazeru loginu
        controller.setAuthenticationManager(context.getBean(AuthenticationManager.class));

        var scene = new Scene(rootPane);
        primaryStage.setTitle("eWheel");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    //context a token sa po zavreti apky vymaze spolu s Context holderom
    @Override
    public void stop() throws Exception {
        SecurityContextHolder.clearContext();
        context.close();
    }
}
