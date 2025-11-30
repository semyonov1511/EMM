package org.example;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.List;

public class EditDataWindow {
    private Stage stage;
    private MainWindow mainWindow;
    private Country country;
    
    private ComboBox<Integer> yearComboBox;
    private TextField gdpField;
    private TextField capitalField;
    private TextField laborResourcesField;
    private TextField nonProductiveConsumptionField;
    private TextField exportField;
    private TextField importField;
    private TextField annualInflationField;
    private TextField exchangeRateField;
    
    public EditDataWindow(MainWindow mainWindow) {
        this.mainWindow = mainWindow;
        this.country = Main.getCountry();
        createUI();
    }
    
    private void createUI() {
        stage = new Stage();
        stage.setTitle("Изменить данные по стране");
        stage.initModality(Modality.APPLICATION_MODAL);
        stage.setWidth(500);
        stage.setHeight(650);
        
        VBox root = new VBox(20);
        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER);
        
        Label titleLabel = new Label("Изменить экономические данные");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        
        // Выбор года
        HBox yearSelectionBox = new HBox(10);
        yearSelectionBox.setAlignment(Pos.CENTER);
        yearSelectionBox.getChildren().add(new Label("Выберите год:"));
        
        yearComboBox = new ComboBox<>();
        yearComboBox.setPrefWidth(200);
        yearComboBox.setOnAction(e -> loadYearData());
        
        yearSelectionBox.getChildren().add(yearComboBox);
        
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));
        grid.setAlignment(Pos.CENTER);
        
        // Поля ввода
        gdpField = createTextField();
        capitalField = createTextField();
        laborResourcesField = createTextField();
        nonProductiveConsumptionField = createTextField();
        exportField = createTextField();
        importField = createTextField();
        annualInflationField = createTextField();
        exchangeRateField = createTextField();
        
        // Инициализация ComboBox после создания полей
        updateYearComboBox();
        
        int row = 0;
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
        Button saveButton = new Button("Сохранить изменения");
        saveButton.setPrefWidth(150);
        saveButton.setOnAction(e -> saveData());
        
        Button cancelButton = new Button("Отмена");
        cancelButton.setPrefWidth(120);
        cancelButton.setOnAction(e -> stage.close());
        
        HBox buttonBox = new HBox(10, saveButton, cancelButton);
        buttonBox.setAlignment(Pos.CENTER);
        
        root.getChildren().addAll(titleLabel, yearSelectionBox, grid, buttonBox);
        
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    
    private TextField createTextField() {
        TextField field = new TextField();
        field.setPrefWidth(200);
        return field;
    }
    
    private void updateYearComboBox() {
        Country.YearlyEconomicData[] data = country.getEconomicData();
        List<Integer> years = new ArrayList<>();
        for (Country.YearlyEconomicData yearlyData : data) {
            years.add(yearlyData.getYear());
        }
        
        if (years.isEmpty()) {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Информация");
            alert.setHeaderText("Нет данных для редактирования");
            alert.setContentText("Сначала добавьте данные через 'Заполнить данные по стране'.");
            alert.showAndWait();
            stage.close();
            return;
        }
        
        yearComboBox.setItems(FXCollections.observableArrayList(years));
        yearComboBox.getSelectionModel().selectFirst();
        loadYearData();
    }
    
    private void loadYearData() {
        Integer selectedYear = yearComboBox.getSelectionModel().getSelectedItem();
        if (selectedYear == null) {
            return;
        }
        
        // Проверка, что поля инициализированы
        if (gdpField == null || capitalField == null || laborResourcesField == null ||
            nonProductiveConsumptionField == null || exportField == null || importField == null ||
            annualInflationField == null || exchangeRateField == null) {
            return;
        }
        
        Country.YearlyEconomicData data = country.getDataByYear(selectedYear);
        if (data != null) {
            gdpField.setText(data.getGdp() != null ? String.valueOf(data.getGdp()) : "");
            capitalField.setText(data.getCapital() != null ? String.valueOf(data.getCapital()) : "");
            laborResourcesField.setText(data.getLaborResources() != null ? String.valueOf(data.getLaborResources()) : "");
            nonProductiveConsumptionField.setText(data.getNonProductiveConsumption() != null ? String.valueOf(data.getNonProductiveConsumption()) : "");
            exportField.setText(data.getExport() != null ? String.valueOf(data.getExport()) : "");
            importField.setText(data.getImportValue() != null ? String.valueOf(data.getImportValue()) : "");
            annualInflationField.setText(data.getAnnualInflation() != null ? String.valueOf(data.getAnnualInflation()) : "");
            exchangeRateField.setText(data.getExchangeRateToUSD() != null ? String.valueOf(data.getExchangeRateToUSD()) : "");
        }
    }
    
    private void saveData() {
        Integer selectedYear = yearComboBox.getSelectionModel().getSelectedItem();
        if (selectedYear == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Ошибка");
            alert.setHeaderText("Год не выбран");
            alert.setContentText("Пожалуйста, выберите год для редактирования.");
            alert.showAndWait();
            return;
        }
        
        try {
            // Парсинг с возможностью null значений
            Double gdp = parseDoubleOrNull(gdpField.getText().trim());
            Double capital = parseDoubleOrNull(capitalField.getText().trim());
            Double laborResources = parseDoubleOrNull(laborResourcesField.getText().trim());
            Double nonProductiveConsumption = parseDoubleOrNull(nonProductiveConsumptionField.getText().trim());
            Double export = parseDoubleOrNull(exportField.getText().trim());
            Double importValue = parseDoubleOrNull(importField.getText().trim());
            Double annualInflation = parseDoubleOrNull(annualInflationField.getText().trim());
            Double exchangeRate = parseDoubleOrNull(exchangeRateField.getText().trim());
            
            Country.YearlyEconomicData data = country.getDataByYear(selectedYear);
            if (data != null) {
                data.setGdp(gdp);
                data.setCapital(capital);
                data.setLaborResources(laborResources);
                data.setNonProductiveConsumption(nonProductiveConsumption);
                data.setExport(export);
                data.setImportValue(importValue);
                data.setAnnualInflation(annualInflation);
                data.setExchangeRateToUSD(exchangeRate);
                
                Alert successAlert = new Alert(Alert.AlertType.INFORMATION);
                successAlert.setTitle("Успех");
                successAlert.setHeaderText("Данные успешно обновлены");
                successAlert.showAndWait();
                
                mainWindow.refreshData();
                stage.close();
            }
            
        } catch (NumberFormatException e) {
            Alert errorAlert = new Alert(Alert.AlertType.ERROR);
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

