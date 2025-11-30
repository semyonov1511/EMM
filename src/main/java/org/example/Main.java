package org.example;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {
    
    private static Country country = new Country();
    
    public static Country getCountry() {
        return country;
    }
    
    public static void setCountry(Country country) {
        Main.country = country;
    }
    
    @Override
    public void start(Stage primaryStage) {
        MainWindow mainWindow = new MainWindow(primaryStage);
        mainWindow.show();
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
