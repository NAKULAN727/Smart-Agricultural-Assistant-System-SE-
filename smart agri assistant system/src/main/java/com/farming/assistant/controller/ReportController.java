package com.farming.assistant.controller;

import com.farming.assistant.service.ReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Controller
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportController {
    
    private final ReportService reportService;
    
    @GetMapping
    public String reportsPage() {
        return "reports";
    }
    
    @GetMapping("/excel")
    public ResponseEntity<byte[]> downloadExcelReport(
            @RequestParam(defaultValue = "7") int days) {
        try {
            LocalDateTime end = LocalDateTime.now();
            LocalDateTime start = end.minusDays(days);
            
            byte[] excelData = reportService.generateExcelReport(start, end);
            
            return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=farm-report.xlsx")
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excelData);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().build();
        }
    }
    
    @GetMapping("/csv")
    public ResponseEntity<String> downloadCSVReport(
            @RequestParam(defaultValue = "7") int days) {
        LocalDateTime end = LocalDateTime.now();
        LocalDateTime start = end.minusDays(days);
        
        String csvData = reportService.generateCSVReport(start, end);
        
        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=farm-report.csv")
            .contentType(MediaType.TEXT_PLAIN)
            .body(csvData);
    }
}