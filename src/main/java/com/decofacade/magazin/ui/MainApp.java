package com.decofacade.magazin.ui;

import com.decofacade.magazin.base.*;
import com.decofacade.magazin.decorators.*;
import com.decofacade.magazin.facade.StudentPortalFacade;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainApp extends Application {
    private final StudentPortalFacade portal =new StudentPortalFacade();

    @Override
    public void start(Stage stage){
        Label title = new Label();
        Button enrollMath = new Button("Enroll Math");
        Button enrollProg = new Button("Enroll Program");
        TextArea output = new TextArea();

        enrollMath.setOnAction(e -> {
            Course course = new MentorSupportDecorator(new CertificateDecorator(new MathCourse()));
            portal.enrollInCourse(course);
            portal.startLearning(course);
            portal.completeCourse(course);
            output.appendText("Finished: " + course.getDescription() + "\n");
        });

        enrollProg.setOnAction(e -> {
            Course course = new GamificationDecorator(new ProgrammingCourse());
            portal.enrollInCourse(course);
            portal.startLearning(course);
            portal.completeCourse(course);
            output.appendText("Finished: " + course.getDescription() + "\n");
        });
        HBox hbox = new HBox(enrollMath, enrollProg);
        VBox layout = new VBox(12, title, enrollMath, enrollProg, output, hbox);

        Scene scene = new Scene(layout, 500, 400);
        stage.setScene(scene);
        stage.setTitle("LMS Demo");
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }



}
