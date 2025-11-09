package com.farming.assistant.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherApiResponse {
    private Current current;
    private Forecast forecast;
    private Location location;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Current {
        @com.fasterxml.jackson.annotation.JsonProperty("temp_c")
        private Double tempC;
        private Double humidity;
        @com.fasterxml.jackson.annotation.JsonProperty("wind_kph")
        private Double windKph;
        private Condition condition;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Forecast {
        private ForecastDay[] forecastday;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class ForecastDay {
        private String date;
        private Day day;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Day {
        @com.fasterxml.jackson.annotation.JsonProperty("maxtemp_c")
        private Double maxtempC;
        @com.fasterxml.jackson.annotation.JsonProperty("mintemp_c")
        private Double mintempC;
        @com.fasterxml.jackson.annotation.JsonProperty("avghumidity")
        private Double avghumidity;
        @com.fasterxml.jackson.annotation.JsonProperty("totalprecip_mm")
        private Double totalprecipMm;
        @com.fasterxml.jackson.annotation.JsonProperty("maxwind_kph")
        private Double maxwindKph;
        private Condition condition;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Condition {
        private String text;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Location {
        private String name;
        private String country;
    }
}