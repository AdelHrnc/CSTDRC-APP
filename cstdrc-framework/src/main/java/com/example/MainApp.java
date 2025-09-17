package com.example;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class MainApp extends Application {

    private Stage stage;

    @Override
    public void start(Stage primaryStage) {
        stage = primaryStage;
        stage.setTitle("CSTDRC Framework");
        showHomeScreen();
        stage.show();
    }

    private void showHomeScreen() {
        Label title = new Label("Creative Support Technology Design Recommendations for\nChildren (CSTDRC) Framework");
        title.setStyle("-fx-font-size: 16px; -fx-font-weight: bold; -fx-text-alignment: center;");

        Button cognitiveBtn = styledButton("Cognitive", "#007BFF");
        Button socioBtn = styledButton("Socio-Emotional", "#8A2BE2");
        Button physicalBtn = styledButton("Physical", "#FFA500");

        cognitiveBtn.setOnAction(e -> showCognitiveScreen());
        socioBtn.setOnAction(e -> showSocioEmotionalScreen());
        physicalBtn.setOnAction(e -> showPhysicalScreen());

        HBox buttonBox = new HBox(15, cognitiveBtn, socioBtn, physicalBtn);
        buttonBox.setStyle("-fx-alignment: center;");

        VBox root = new VBox(20, title, buttonBox);
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        stage.setScene(new Scene(root, 600, 400));
    }

    private Button styledButton(String text, String color) {
        Button btn = new Button(text);
        btn.setStyle("-fx-background-color: transparent; -fx-border-color: " + color + "; -fx-border-radius: 15; -fx-padding: 8 15; -fx-font-size: 14px;");
        return btn;
    }

    private void showCognitiveScreen() {
        Label title = new Label("Cognitive");
        title.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Button ideaBtn = styledButton("Enabling Idea Generation", "#007BFF");
        Button execBtn = styledButton("Structure and Executing Ideas", "#007BFF");

        VBox root = new VBox(20, title, ideaBtn, execBtn);
        root.setStyle("-fx-alignment: center; -fx-padding: 20; -fx-background-color: #ccfaff;");

        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showHomeScreen());
        root.getChildren().add(backBtn);

        stage.setScene(new Scene(root, 600, 400));
    }

    private void showSocioEmotionalScreen() {
        Label label = new Label("Socio-Emotional (Coming Soon!)");
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showHomeScreen());

        VBox root = new VBox(20, label, backBtn);
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        stage.setScene(new Scene(root, 600, 400));
    }

    private void showPhysicalScreen() {
        Label label = new Label("Physical (Coming Soon!)");
        Button backBtn = new Button("← Back");
        backBtn.setOnAction(e -> showHomeScreen());

        VBox root = new VBox(20, label, backBtn);
        root.setStyle("-fx-alignment: center; -fx-padding: 20;");

        stage.setScene(new Scene(root, 600, 400));
    }

    public static void main(String[] args) {
        launch(args);
    }
}
