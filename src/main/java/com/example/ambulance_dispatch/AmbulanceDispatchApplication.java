package com.example.ambulance_dispatch;

import com.example.ambulance_dispatch.util.SpringFXMLLoader;
import javafx.application.Application;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class AmbulanceDispatchApplication extends Application {

    private ConfigurableApplicationContext springContext;

    @Override
    public void init() {
        springContext = SpringApplication.run(AmbulanceDispatchApplication.class);
    }

    @Override
    public void start(Stage stage) throws Exception {
    SpringFXMLLoader loader = new SpringFXMLLoader(springContext);
    Parent root = (Parent) loader.load("/dashboard.fxml");  // pass path as string here

    Scene scene = new Scene(root);
    stage.setScene(scene);
    stage.show();
    }

    @Override
    public void stop() {
        springContext.close();
    }
}
