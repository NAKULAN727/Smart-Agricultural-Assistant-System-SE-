package com.farming.assistant.service;

import com.farming.assistant.entity.SensorData;
import com.farming.assistant.entity.WeatherData;
import lombok.RequiredArgsConstructor;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReportService {
    
    private final SensorDataService sensorDataService;
    private final WeatherService weatherService;
    
    public byte[] generateExcelReport(LocalDateTime start, LocalDateTime end) throws IOException {
        Workbook workbook = new XSSFWorkbook();
        
        // Sensor Data Sheet
        Sheet sensorSheet = workbook.createSheet("Sensor Data");
        createSensorDataSheet(sensorSheet, start, end);
        
        // Weather Data Sheet
        Sheet weatherSheet = workbook.createSheet("Weather Data");
        createWeatherDataSheet(weatherSheet);
        
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        workbook.write(outputStream);
        workbook.close();
        
        return outputStream.toByteArray();
    }
    
    private void createSensorDataSheet(Sheet sheet, LocalDateTime start, LocalDateTime end) {
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Date/Time");
        headerRow.createCell(1).setCellValue("Soil Moisture (%)");
        headerRow.createCell(2).setCellValue("Soil Temperature (°C)");
        headerRow.createCell(3).setCellValue("Humidity (%)");
        headerRow.createCell(4).setCellValue("Light Intensity");
        
        List<SensorData> data = sensorDataService.getDataBetweenDates(start, end);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        for (int i = 0; i < data.size(); i++) {
            Row row = sheet.createRow(i + 1);
            SensorData sensor = data.get(i);
            row.createCell(0).setCellValue(sensor.getRecordedAt().format(formatter));
            row.createCell(1).setCellValue(sensor.getSoilMoisture() != null ? sensor.getSoilMoisture() : 0);
            row.createCell(2).setCellValue(sensor.getSoilTemperature() != null ? sensor.getSoilTemperature() : 0);
            row.createCell(3).setCellValue(sensor.getHumidity() != null ? sensor.getHumidity() : 0);
            row.createCell(4).setCellValue(sensor.getLightIntensity() != null ? sensor.getLightIntensity() : 0);
        }
    }
    
    private void createWeatherDataSheet(Sheet sheet) {
        Row headerRow = sheet.createRow(0);
        headerRow.createCell(0).setCellValue("Date/Time");
        headerRow.createCell(1).setCellValue("Location");
        headerRow.createCell(2).setCellValue("Temperature (°C)");
        headerRow.createCell(3).setCellValue("Humidity (%)");
        headerRow.createCell(4).setCellValue("Pressure (hPa)");
        headerRow.createCell(5).setCellValue("Wind Speed (m/s)");
        headerRow.createCell(6).setCellValue("Description");
        
        List<WeatherData> data = weatherService.getCurrentWeatherData();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        for (int i = 0; i < data.size(); i++) {
            Row row = sheet.createRow(i + 1);
            WeatherData weather = data.get(i);
            row.createCell(0).setCellValue(weather.getFetchedAt().format(formatter));
            row.createCell(1).setCellValue(weather.getLocation() != null ? weather.getLocation() : "");
            row.createCell(2).setCellValue(weather.getTemperature() != null ? weather.getTemperature() : 0);
            row.createCell(3).setCellValue(weather.getHumidity() != null ? weather.getHumidity() : 0);
            row.createCell(4).setCellValue(weather.getPressure() != null ? weather.getPressure() : 0);
            row.createCell(5).setCellValue(weather.getWindSpeed() != null ? weather.getWindSpeed() : 0);
            row.createCell(6).setCellValue(weather.getDescription() != null ? weather.getDescription() : "");
        }
    }
    
    public String generateCSVReport(LocalDateTime start, LocalDateTime end) {
        StringBuilder csv = new StringBuilder();
        
        // Sensor Data Section
        csv.append("SENSOR DATA\n");
        csv.append("Date/Time,Soil Moisture (%),Soil Temperature (°C),Humidity (%),Light Intensity\n");
        
        List<SensorData> sensorData = sensorDataService.getDataBetweenDates(start, end);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        
        for (SensorData sensor : sensorData) {
            csv.append(sensor.getRecordedAt().format(formatter)).append(",")
               .append(sensor.getSoilMoisture() != null ? sensor.getSoilMoisture() : 0).append(",")
               .append(sensor.getSoilTemperature() != null ? sensor.getSoilTemperature() : 0).append(",")
               .append(sensor.getHumidity() != null ? sensor.getHumidity() : 0).append(",")
               .append(sensor.getLightIntensity() != null ? sensor.getLightIntensity() : 0).append("\n");
        }
        
        // Weather Data Section
        csv.append("\nWEATHER DATA\n");
        csv.append("Date/Time,Location,Temperature (°C),Humidity (%),Pressure (hPa),Wind Speed (m/s),Description\n");
        
        List<WeatherData> weatherData = weatherService.getCurrentWeatherData();
        for (WeatherData weather : weatherData) {
            csv.append(weather.getFetchedAt().format(formatter)).append(",")
               .append(weather.getLocation() != null ? weather.getLocation() : "").append(",")
               .append(weather.getTemperature() != null ? weather.getTemperature() : 0).append(",")
               .append(weather.getHumidity() != null ? weather.getHumidity() : 0).append(",")
               .append(weather.getPressure() != null ? weather.getPressure() : 0).append(",")
               .append(weather.getWindSpeed() != null ? weather.getWindSpeed() : 0).append(",")
               .append(weather.getDescription() != null ? weather.getDescription() : "").append("\n");
        }
        
        return csv.toString();
    }
}