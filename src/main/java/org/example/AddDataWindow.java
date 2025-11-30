package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

public class AddDataWindow {
    private Stage stage;
    private MainWindow mainWindow;
    private Country country;
    
    private TextField yearField;
    private TextField gdpField;
    private TextField capitalField;
    private TextField laborResourcesField;
    private TextField nonProductiveConsumptionField;
    private TextField exportField;
    private TextField importField;
    private TextField annualInflationField;
    private TextField exchangeRateField;
    
    public AddDataWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.country = Main.getCountry();
        createUI();
    }
    
    private void createUI() {
        stage = new Stage();
        stage.setTitle("Заполнить данные по стране");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setWidth(500);
        stage.setHeight(600);
        
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        
        Label titleLabel = new Label("Введите экономические данные");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);
        
        // Поля ввода
        yearField = createTextField();
        gdpField = createTextField();
        capitalField = createTextField();
        laborResourcesField = createTextField();
        nonProductiveConsumptionField = createTextField();
        exportField = createTextField();
        importField = createTextField();
        annualInflationField = createTextField();
        exchangeRateField = createTextField();
        
        int row = 0;
        grid.add(new Label("Год:"), 0, row);
        grid.add(yearField, 1, row++);
        
        grid.add(new Label("ВВП:"), 0, row);
        grid.add(gdpField, 1, row++);
        
        grid.add(new Label("Капитал:"), 0, row);
        grid.add(capitalField, 1, row++);
        
        grid.add(new Label("Трудовые ресурсы:"), 0, row);
        grid.add(laborResourcesField, 1, row++);
        
        grid.add(new Label("Непроизводственное потребление:"), 0, row);
        grid.add(nonProductiveConsumptionField, 1, row++);
        
        grid.add(new Label("Экспорт:"), 0, row);
        grid.add(exportField, 1, row++);
        
        grid.add(new Label("Импорт:"), 0, row);
        grid.add(importField, 1, row++);
        
        grid.add(new Label("Годовая инфляция (%):"), 0, row);
        grid.add(annualInflationField, 1, row++);
        
        grid.add(new Label("Курс к USD:"), 0, row);
        grid.add(exchangeRateField, 1, row++);
        
        // Кнопки
        Button saveButton = new Button("Сохранить");
        saveButton.setPrefWidth(120);
        saveButton.setOnAction(e -> saveData());
        
        Button cancelButton = new Button("Отмена");
        cancelButton.setPrefWidth(120);
        cancelButton.setOnAction(e -> stage.close());
        
        HBox buttonBox = new HBox(10, saveButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER);
        
        root.getChildren().addAll(titleLabel, grid, buttonBox);
        
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    
    private TextField createTextField() {
        TextField field = new TextField();
        field.setPrefWidth(200);
        return field;
    }
    
    private void saveData() {
        try {
            int year = Integer.parseInt(yearField.getText().trim());
            
            // Парсинг с возможностью null значений
            Double gdp = parseDoubleOrNull(gdpField.getText().trim());
            Double capital = parseDoubleOrNull(capitalField.getText().trim());
            Double laborResources = parseDoubleOrNull(laborResourcesField.getText().trim());
            Double nonProductiveConsumption = parseDoubleOrNull(nonProductiveConsumptionField.getText().trim());
            Double export = parseDoubleOrNull(exportField.getText().trim());
            Double importValue = parseDoubleOrNull(importField.getText().trim());
            Double annualInflation = parseDoubleOrNull(annualInflationField.getText().trim());
            Double exchangeRate = parseDoubleOrNull(exchangeRateField.getText().trim());
            
            // Проверка, существует ли уже данные за этот год
            Country.YearlyEconomicData existingData = country.getDataByYear(year);
            if (existingData != null) {
                javafx.scene.control.Alert alert = new javafx.scene.control.Alert(
                    javafx.scene.control.Alert.AlertType.WARNING);
                alert.setTitle("Предупреждение");
                alert.setHeaderText("Данные за этот год уже существуют");
                alert.setContentText("Используйте 'Изменить данные по стране' для редактирования.");
                alert.showAndWait();
                return;
            }
            
            Country.YearlyEconomicData newData = new Country.YearlyEconomicData(
                year, gdp, capital, laborResources, nonProductiveConsumption,
                export, importValue, annualInflation, exchangeRate
            );
            
            country.addYearlyData(newData);
            
            javafx.scene.control.Alert successAlert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.INFORMATION);
            successAlert.setTitle("Успех");
            successAlert.setHeaderText("Данные успешно добавлены");
            successAlert.showAndWait();
            
            mainWindow.refreshData();
            stage.close();
            
        } catch (NumberFormatException e) {
            javafx.scene.control.Alert errorAlert = new javafx.scene.control.Alert(
                javafx.scene.control.Alert.AlertType.ERROR);
            errorAlert.setTitle("Ошибка");
            errorAlert.setHeaderText("Неверный формат данных");
            errorAlert.setContentText("Пожалуйста, введите корректные числовые значения или оставьте поле пустым.");
            errorAlert.showAndWait();
        }
    }
    
    private Double parseDoubleOrNull(String text) {
        if (text == null || text.trim().isEmpty()) {
            return null;
        }
        try {
            return Double.parseDouble(text.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
    
    public void show() {
        stage.showAndWait();
    }
}

