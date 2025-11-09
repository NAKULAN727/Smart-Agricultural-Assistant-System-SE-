package com.farming.assistant.dto;

import lombok.Data;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {
    private DataWrapper data;
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DataWrapper {
        private Timeline[] timelines;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Timeline {
        private String timestep;
        private Interval[] intervals;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Interval {
        private String startTime;
        private Values values;
    }
    
    @Data
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Values {
        private Double temperature;
        private Double humidity;
        private Double pressureSeaLevel;
        private Double windSpeed;
        private Integer weatherCode;
    }
}