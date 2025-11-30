package org.example;

/**
 * Класс Country представляет страну с экономическими данными за различные годы
 */
public class Country {
    
    /**
     * Вложенный класс для хранения экономических данных за один год
     */
    public static class YearlyEconomicData {
        private int year; // Год
        private double gdp; // ВВП
        private double capital; // Капитал
        private double laborResources; // Трудовые ресурсы (Численность населения * Годовая зарплата)
        private double nonProductiveConsumption; // Объем непроизводственного потребления
        private double export; // Экспорт
        private double importValue; // Импорт
        private double annualInflation; // Годовая инфляция
        private double exchangeRateToUSD; // Кросс-курс национальной валюты к доллару USD
        
        // Конструктор
        public YearlyEconomicData(int year, double gdp, double capital, 
                                 double laborResources, double nonProductiveConsumption,
                                 double export, double importValue, 
                                 double annualInflation, double exchangeRateToUSD) {
            this.year = year;
            this.gdp = gdp;
            this.capital = capital;
            this.laborResources = laborResources;
            this.nonProductiveConsumption = nonProductiveConsumption;
            this.export = export;
            this.importValue = importValue;
            this.annualInflation = annualInflation;
            this.exchangeRateToUSD = exchangeRateToUSD;
        }
        
        // Геттеры и сеттеры
        public int getYear() {
            return year;
        }
        
        public void setYear(int year) {
            this.year = year;
        }
        
        public double getGdp() {
            return gdp;
        }
        
        public void setGdp(double gdp) {
            this.gdp = gdp;
        }
        
        public double getCapital() {
            return capital;
        }
        
        public void setCapital(double capital) {
            this.capital = capital;
        }
        
        public double getLaborResources() {
            return laborResources;
        }
        
        public void setLaborResources(double laborResources) {
            this.laborResources = laborResources;
        }
        
        public double getNonProductiveConsumption() {
            return nonProductiveConsumption;
        }
        
        public void setNonProductiveConsumption(double nonProductiveConsumption) {
            this.nonProductiveConsumption = nonProductiveConsumption;
        }
        
        public double getExport() {
            return export;
        }
        
        public void setExport(double export) {
            this.export = export;
        }
        
        public double getImportValue() {
            return importValue;
        }
        
        public void setImportValue(double importValue) {
            this.importValue = importValue;
        }
        
        public double getAnnualInflation() {
            return annualInflation;
        }
        
        public void setAnnualInflation(double annualInflation) {
            this.annualInflation = annualInflation;
        }
        
        public double getExchangeRateToUSD() {
            return exchangeRateToUSD;
        }
        
        public void setExchangeRateToUSD(double exchangeRateToUSD) {
            this.exchangeRateToUSD = exchangeRateToUSD;
        }
        
        @Override
        public String toString() {
            return String.format(
                "YearlyEconomicData{year=%d, gdp=%.2f, capital=%.2f, laborResources=%.2f, " +
                "nonProductiveConsumption=%.2f, export=%.2f, import=%.2f, " +
                "annualInflation=%.2f%%, exchangeRateToUSD=%.4f}",
                year, gdp, capital, laborResources, nonProductiveConsumption,
                export, importValue, annualInflation, exchangeRateToUSD
            );
        }
    }
    
    // Массив экономических данных по годам
    private YearlyEconomicData[] economicData;
    
    // Конструктор
    public Country() {
        this.economicData = new YearlyEconomicData[0];
    }
    
    public Country(YearlyEconomicData[] economicData) {
        this.economicData = economicData != null ? economicData : new YearlyEconomicData[0];
    }
    
    // Геттеры и сеттеры
    public YearlyEconomicData[] getEconomicData() {
        return economicData;
    }
    
    public void setEconomicData(YearlyEconomicData[] economicData) {
        this.economicData = economicData != null ? economicData : new YearlyEconomicData[0];
    }
    
    /**
     * Добавляет данные за новый год
     */
    public void addYearlyData(YearlyEconomicData data) {
        YearlyEconomicData[] newData = new YearlyEconomicData[economicData.length + 1];
        System.arraycopy(economicData, 0, newData, 0, economicData.length);
        newData[economicData.length] = data;
        this.economicData = newData;
    }
    
    /**
     * Получает данные за конкретный год
     */
    public YearlyEconomicData getDataByYear(int year) {
        for (YearlyEconomicData data : economicData) {
            if (data.getYear() == year) {
                return data;
            }
        }
        return null;
    }
}



