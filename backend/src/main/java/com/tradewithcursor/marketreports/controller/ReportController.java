package com.tradewithcursor.marketreports.controller;

import com.tradewithcursor.marketreports.model.ExchangeReportResponse;
import com.tradewithcursor.marketreports.service.ReportService;
import jakarta.validation.constraints.Pattern;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@Validated
@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/exchanges")
    public List<String> exchanges() {
        return reportService.supportedExchanges();
    }

    @GetMapping("/{exchangeCode}/top5")
    public ExchangeReportResponse top5(
            @PathVariable
            @Pattern(regexp = "IN|US|DE|CN|UK", message = "Valid values: IN, US, DE, CN, UK")
            String exchangeCode
    ) {
        try {
            return reportService.topReportsFor(exchangeCode);
        } catch (IllegalArgumentException ex) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, ex.getMessage(), ex);
        }
    }

    @GetMapping("/all")
    public ResponseEntity<Map<String, ExchangeReportResponse>> allTop5() {
        Map<String, ExchangeReportResponse> payload = Map.of(
                "IN", reportService.topReportsFor("IN"),
                "US", reportService.topReportsFor("US"),
                "DE", reportService.topReportsFor("DE"),
                "CN", reportService.topReportsFor("CN"),
                "UK", reportService.topReportsFor("UK")
        );
        return ResponseEntity.ok(payload);
    }
}
