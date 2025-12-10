package com.crewmeister.cmcodingchallenge.controller;

import com.crewmeister.cmcodingchallenge.domain.ExchangeRate;
import com.crewmeister.cmcodingchallenge.dto.ConversionResultDto;
import com.crewmeister.cmcodingchallenge.service.ExchangeRateService;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ExchangeRateController {

    private final ExchangeRateService exchangeRateService;

    //Get a list of all available currencies
    @GetMapping("/currencies")
    public ResponseEntity<List<String>> getCurrencies() {
        return ResponseEntity.ok(exchangeRateService.getAllCurrencies());
    }

    //Get all EUR-FX exchange rates at all available dates
    @GetMapping("/rates")
    public ResponseEntity<List<ExchangeRate>> getAllRates() {
        return ResponseEntity.ok(exchangeRateService.getAllRates());
    }

    //Get the EUR-FX exchange rate at particular day
    @GetMapping("/rates/{date}")
    public ResponseEntity<List<ExchangeRate>> getRatesByDate(
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return ResponseEntity.ok(exchangeRateService.getRatesForDate(date));
    }

    //Get a foreign exchange amount for a given currency converted to EUR on a particular day
    @GetMapping("/convert")
    public ResponseEntity<ConversionResultDto> convertCurrency(
            @RequestParam BigDecimal amount,
            @RequestParam String currency,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {

        BigDecimal result = exchangeRateService.convert(currency, amount, date);

        return ResponseEntity.ok(new ConversionResultDto(
                date,
                currency.toUpperCase(),
                "EUR",
                amount,
                result
        ));
    }
}