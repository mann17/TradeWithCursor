package com.tradewithcursor.marketreports.model;

import java.math.BigDecimal;

public record StockReport(
        String symbol,
        String companyName,
        BigDecimal price,
        BigDecimal changePercent,
        long volume,
        String reportType
) {
}
