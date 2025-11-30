package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class MainWindow {
    private Stage stage;
    private Country country;
    
    public MainWindow(Stage stage) {
        this.stage = stage;
        this.country = Main.getCountry();
        createUI();
    }
    
    private void createUI() {
        stage.setTitle("Управление данными по стране");
        stage.setWidth(900);
        stage.setHeight(700);
        
        BorderPane root = new BorderPane();
        root.setPadding(new Insets(20));
        
        // Заголовок
        Label titleLabel = new Label("Экономические данные по стране");
        titleLabel.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");
        
        // Кнопки
        Button addDataButton = new Button("Заполнить данные по стране");
        addDataButton.setPrefWidth(250);
        addDataButton.setPrefHeight(40);
        addDataButton.setStyle("-fx-font-size: 14px;");
        addDataButton.setOnAction(e -> openAddDataWindow());
        
        Button editDataButton = new Button("Изменить данные по стране");
        editDataButton.setPrefWidth(250);
        editDataButton.setPrefHeight(40);
        editDataButton.setStyle("-fx-font-size: 14px;");
        editDataButton.setOnAction(e -> openEditDataWindow());
        
        HBox buttonBox = new HBox(20, addDataButton, editDataButton);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(20, 0, 20, 0));
        
        // Область отображения данных
        VBox dataDisplayArea = createDataDisplayArea();
        ScrollPane scrollPane = new ScrollPane(dataDisplayArea);
        scrollPane.setFitToWidth(true);
        scrollPane.setPadding(new Insets(10));
        
        // Основной контейнер
        VBox mainContainer = new VBox(20, titleLabel, buttonBox, scrollPane);
        mainContainer.setAlignment(Pos.TOP_CENTER);
        mainContainer.setPadding(new Insets(20));
        
        root.setCenter(mainContainer);
        
        Scene scene = new Scene(root);
        stage.setScene(scene);
    }
    
    private VBox createDataDisplayArea() {
        VBox dataBox = new VBox(10);
        dataBox.setPadding(new Insets(10));
        
        Label dataTitle = new Label("Актуальное состояние данных:");
        dataTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        dataBox.getChildren().add(dataTitle);
        
        Country.YearlyEconomicData[] data = country.getEconomicData();
        
        if (data.length == 0) {
            Label emptyLabel = new Label("Данные отсутствуют. Нажмите 'Заполнить данные по стране' для добавления.");
            emptyLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: gray;");
            dataBox.getChildren().add(emptyLabel);
        } else {
            // Сортировка данных по годам (по возрастанию)
            java.util.Arrays.sort(data, (d1, d2) -> Integer.compare(d1.getYear(), d2.getYear()));
            
            for (Country.YearlyEconomicData yearlyData : data) {
                VBox yearBox = createYearDataBox(yearlyData);
                dataBox.getChildren().add(yearBox);
            }
        }
        
        return dataBox;
    }
    
    private VBox createYearDataBox(Country.YearlyEconomicData data) {
        VBox yearBox = new VBox(5);
        yearBox.setStyle("-fx-border-color: #cccccc; -fx-border-width: 1; -fx-border-radius: 5; -fx-background-color: #f5f5f5;");
        yearBox.setPadding(new Insets(15));
        
        Label yearLabel = new Label("Год: " + data.getYear());
        yearLabel.setStyle("-fx-font-size: 16px; -fx-font-weight: bold;");
        
        VBox detailsBox = new VBox(3);
        detailsBox.getChildren().addAll(
            createDataRow("ВВП:", formatNullableDouble(data.getGdp(), "%.2f")),
            createDataRow("Капитал:", formatNullableDouble(data.getCapital(), "%.2f")),
            createDataRow("Трудовые ресурсы:", formatNullableDouble(data.getLaborResources(), "%.2f")),
            createDataRow("Непроизводственное потребление:", formatNullableDouble(data.getNonProductiveConsumption(), "%.2f")),
            createDataRow("Экспорт:", formatNullableDouble(data.getExport(), "%.2f")),
            createDataRow("Импорт:", formatNullableDouble(data.getImportValue(), "%.2f")),
            createDataRow("Годовая инфляция:", formatNullableDouble(data.getAnnualInflation(), "%.2f%%")),
            createDataRow("Курс к USD:", formatNullableDouble(data.getExchangeRateToUSD(), "%.4f"))
        );
        
        yearBox.getChildren().addAll(yearLabel, detailsBox);
        
        return yearBox;
    }
    
    private HBox createDataRow(String label, String value) {
        HBox row = new HBox(10);
        Label labelControl = new Label(label);
        labelControl.setPrefWidth(250);
        labelControl.setStyle("-fx-font-size: 13px;");
        Label valueControl = new Label(value);
        valueControl.setStyle("-fx-font-size: 13px; -fx-font-weight: bold;");
        row.getChildren().addAll(labelControl, valueControl);
        return row;
    }
    
    private String formatNullableDouble(Double value, String format) {
        if (value == null) {
            return "не указано";
        }
        return String.format(format, value);
    }
    
    private void openAddDataWindow() {
        AddDataWindow addWindow = new AddDataWindow(this);
        addWindow.show();
    }
    
    private void openEditDataWindow() {
        EditDataWindow editWindow = new EditDataWindow(this);
        editWindow.show();
    }
    
    public void refreshData() {
        createUI();
    }
    
    public void show() {
        stage.show();
    }
}

