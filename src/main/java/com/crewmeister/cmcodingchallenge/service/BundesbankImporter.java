package com.crewmeister.cmcodingchallenge.service;

import com.crewmeister.cmcodingchallenge.domain.ExchangeRate;
import com.crewmeister.cmcodingchallenge.repository.ExchangeRateRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.io.BufferedReader;
import java.io.StringReader;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class BundesbankImporter implements CommandLineRunner {

    private final ExchangeRateRepository repository;
    private final RestTemplate restTemplate = new RestTemplate();
    private static final List<String> CURRENCIES_TO_FETCH = Arrays.asList("USD", "GBP", "CHF", "JPY");
    private static final String URL_TEMPLATE =
            "https://www.bundesbank.de/statistic-rmi/StatisticDownload?tsId=BBEX3.D.%s.EUR.BB.AC.000&its_csvFormat=en&mode=its";

    @Override
    public void run(String... args) {
        log.info("Starting Bundesbank data import...");
        for (String currency : CURRENCIES_TO_FETCH) {
            try {
                importCurrency(currency);
            } catch (Exception e) {
                log.error("Failed to import currency {}: {}", currency, e.getMessage());
            }
        }

        log.info("Import completed. Total rates in DB: {}", repository.count());
    }

    private void importCurrency(String currency) {
        String url = String.format(URL_TEMPLATE, currency);
        String csvData = restTemplate.getForObject(url, String.class);
        if (csvData == null || csvData.isEmpty()) return;
        try (BufferedReader reader = new BufferedReader(new StringReader(csvData))) {
            String line;
            boolean dataSectionStarted = false;
            while ((line = reader.readLine()) != null) {
                if (!dataSectionStarted) {
                    if (line.matches("^\\d{4}-\\d{2}-\\d{2},.*")) {
                        dataSectionStarted = true;
                    } else {
                        continue;
                    }
                }
                String[] parts = line.split(",");
                if (parts.length >= 2) {
                    try {
                        String dateStr = parts[0];
                        String rateStr = parts[1];
                        if (rateStr.equalsIgnoreCase(".")) continue;
                        LocalDate date = LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
                        BigDecimal rate = new BigDecimal(rateStr);
                        ExchangeRate entity = ExchangeRate.builder()
                                .currency(currency)
                                .date(date)
                                .rate(rate)
                                .build();
                        repository.save(entity);
                    } catch (Exception e) {
                    }
                }
            }
            log.info("Successfully imported rates for {}", currency);
        } catch (Exception e) {
            throw new RuntimeException("Error parsing CSV for " + currency, e);
        }
    }
}