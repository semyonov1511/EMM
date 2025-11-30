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
        private Double gdp; // ВВП
        private Double capital; // Капитал
        private Double laborResources; // Трудовые ресурсы (Численность населения * Годовая зарплата)
        private Double nonProductiveConsumption; // Объем непроизводственного потребления
        private Double export; // Экспорт
        private Double importValue; // Импорт
        private Double annualInflation; // Годовая инфляция
        private Double exchangeRateToUSD; // Кросс-курс национальной валюты к доллару USD
        
        // Конструктор
        public YearlyEconomicData(int year, Double gdp, Double capital, 
                                 Double laborResources, Double nonProductiveConsumption,
                                 Double export, Double importValue, 
                                 Double annualInflation, Double exchangeRateToUSD) {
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
        
        public Double getGdp() {
            return gdp;
        }
        
        public void setGdp(Double gdp) {
            this.gdp = gdp;
        }
        
        public Double getCapital() {
            return capital;
        }
        
        public void setCapital(Double capital) {
            this.capital = capital;
        }
        
        public Double getLaborResources() {
            return laborResources;
        }
        
        public void setLaborResources(Double laborResources) {
            this.laborResources = laborResources;
        }
        
        public Double getNonProductiveConsumption() {
            return nonProductiveConsumption;
        }
        
        public void setNonProductiveConsumption(Double nonProductiveConsumption) {
            this.nonProductiveConsumption = nonProductiveConsumption;
        }
        
        public Double getExport() {
            return export;
        }
        
        public void setExport(Double export) {
            this.export = export;
        }
        
        public Double getImportValue() {
            return importValue;
        }
        
        public void setImportValue(Double importValue) {
            this.importValue = importValue;
        }
        
        public Double getAnnualInflation() {
            return annualInflation;
        }
        
        public void setAnnualInflation(Double annualInflation) {
            this.annualInflation = annualInflation;
        }
        
        public Double getExchangeRateToUSD() {
            return exchangeRateToUSD;
        }
        
        public void setExchangeRateToUSD(Double exchangeRateToUSD) {
            this.exchangeRateToUSD = exchangeRateToUSD;
        }
        
        @Override
        public String toString() {
            return String.format(
                "YearlyEconomicData{year=%d, gdp=%s, capital=%s, laborResources=%s, " +
                "nonProductiveConsumption=%s, export=%s, import=%s, " +
                "annualInflation=%s%%, exchangeRateToUSD=%s}",
                year, 
                gdp != null ? String.format("%.2f", gdp) : "null",
                capital != null ? String.format("%.2f", capital) : "null",
                laborResources != null ? String.format("%.2f", laborResources) : "null",
                nonProductiveConsumption != null ? String.format("%.2f", nonProductiveConsumption) : "null",
                export != null ? String.format("%.2f", export) : "null",
                importValue != null ? String.format("%.2f", importValue) : "null",
                annualInflation != null ? String.format("%.2f", annualInflation) : "null",
                exchangeRateToUSD != null ? String.format("%.4f", exchangeRateToUSD) : "null"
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



