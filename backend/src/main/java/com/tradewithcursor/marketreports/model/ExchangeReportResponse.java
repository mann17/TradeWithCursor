package com.tradewithcursor.marketreports.model;

import java.time.Instant;
import java.util.List;

public record ExchangeReportResponse(
        String exchangeCode,
        String exchangeName,
        Instant generatedAt,
        List<StockReport> topReports
) {
}
