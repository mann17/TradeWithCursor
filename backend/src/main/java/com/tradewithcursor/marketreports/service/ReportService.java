package com.tradewithcursor.marketreports.service;

import com.tradewithcursor.marketreports.model.ExchangeReportResponse;
import com.tradewithcursor.marketreports.model.StockReport;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Service
public class ReportService {

    private static final Map<String, String> EXCHANGE_NAMES = Map.of(
            "IN", "NSE / BSE (India)",
            "US", "NYSE / NASDAQ (United States)",
            "DE", "Frankfurt Stock Exchange (Germany)",
            "CN", "Shanghai / Shenzhen (China)",
            "UK", "London Stock Exchange (United Kingdom)"
    );

    private static final Map<String, List<StockReport>> REPORTS = Map.of(
            "IN", List.of(
                    new StockReport("RELIANCE", "Reliance Industries", new BigDecimal("2948.55"), new BigDecimal("2.14"), 8_210_000L, "Top Gainer"),
                    new StockReport("TCS", "Tata Consultancy Services", new BigDecimal("4138.10"), new BigDecimal("1.52"), 2_445_000L, "Volume Spike"),
                    new StockReport("HDFCBANK", "HDFC Bank", new BigDecimal("1776.20"), new BigDecimal("-0.62"), 6_880_000L, "Top Traded"),
                    new StockReport("INFY", "Infosys", new BigDecimal("1522.75"), new BigDecimal("1.01"), 7_140_000L, "Momentum"),
                    new StockReport("ICICIBANK", "ICICI Bank", new BigDecimal("1268.40"), new BigDecimal("0.88"), 5_201_000L, "52W High Watch")
            ),
            "US", List.of(
                    new StockReport("AAPL", "Apple Inc.", new BigDecimal("214.31"), new BigDecimal("0.96"), 51_200_000L, "Top Traded"),
                    new StockReport("MSFT", "Microsoft Corp.", new BigDecimal("468.18"), new BigDecimal("1.33"), 24_980_000L, "Top Gainer"),
                    new StockReport("NVDA", "NVIDIA Corp.", new BigDecimal("1330.44"), new BigDecimal("3.22"), 31_870_000L, "AI Momentum"),
                    new StockReport("AMZN", "Amazon.com Inc.", new BigDecimal("201.76"), new BigDecimal("-0.44"), 36_410_000L, "Pullback Watch"),
                    new StockReport("TSLA", "Tesla Inc.", new BigDecimal("242.88"), new BigDecimal("2.71"), 95_350_000L, "High Beta")
            ),
            "DE", List.of(
                    new StockReport("SAP", "SAP SE", new BigDecimal("198.25"), new BigDecimal("1.17"), 1_220_000L, "Top Gainer"),
                    new StockReport("SIE", "Siemens AG", new BigDecimal("183.40"), new BigDecimal("0.73"), 995_000L, "Industrial Strength"),
                    new StockReport("BAS", "BASF SE", new BigDecimal("52.18"), new BigDecimal("-0.85"), 1_810_000L, "Mean Reversion"),
                    new StockReport("BMW", "BMW AG", new BigDecimal("109.02"), new BigDecimal("1.42"), 1_530_000L, "Auto Momentum"),
                    new StockReport("DTE", "Deutsche Telekom", new BigDecimal("25.44"), new BigDecimal("0.39"), 2_040_000L, "Defensive Pick")
            ),
            "CN", List.of(
                    new StockReport("600519", "Kweichow Moutai", new BigDecimal("1800.15"), new BigDecimal("0.62"), 1_320_000L, "Blue Chip Watch"),
                    new StockReport("601318", "Ping An Insurance", new BigDecimal("50.21"), new BigDecimal("1.09"), 4_950_000L, "Financial Strength"),
                    new StockReport("600036", "China Merchants Bank", new BigDecimal("41.80"), new BigDecimal("-0.34"), 6_210_000L, "Top Traded"),
                    new StockReport("000858", "Wuliangye Yibin", new BigDecimal("169.74"), new BigDecimal("2.28"), 2_180_000L, "Top Gainer"),
                    new StockReport("601012", "LONGi Green Energy", new BigDecimal("22.06"), new BigDecimal("1.96"), 8_430_000L, "Green Energy Focus")
            ),
            "UK", List.of(
                    new StockReport("AZN", "AstraZeneca", new BigDecimal("111.40"), new BigDecimal("0.72"), 2_650_000L, "Defensive Pick"),
                    new StockReport("HSBA", "HSBC Holdings", new BigDecimal("7.11"), new BigDecimal("1.43"), 15_240_000L, "Top Traded"),
                    new StockReport("SHEL", "Shell plc", new BigDecimal("30.85"), new BigDecimal("-0.27"), 8_120_000L, "Energy Watch"),
                    new StockReport("ULVR", "Unilever", new BigDecimal("42.26"), new BigDecimal("0.55"), 2_230_000L, "Steady Performer"),
                    new StockReport("BP", "BP plc", new BigDecimal("5.52"), new BigDecimal("1.18"), 24_780_000L, "Volume Spike")
            )
    );

    public List<String> supportedExchanges() {
        return EXCHANGE_NAMES.keySet().stream().sorted().toList();
    }

    public ExchangeReportResponse topReportsFor(String exchangeCode) {
        String normalized = exchangeCode.toUpperCase();
        if (!REPORTS.containsKey(normalized)) {
            throw new IllegalArgumentException("Unsupported exchange code: " + exchangeCode);
        }

        return new ExchangeReportResponse(
                normalized,
                EXCHANGE_NAMES.get(normalized),
                Instant.now(),
                REPORTS.get(normalized)
        );
    }
}
