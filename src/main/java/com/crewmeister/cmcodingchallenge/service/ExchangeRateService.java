package com.crewmeister.cmcodingchallenge.service;
import com.crewmeister.cmcodingchallenge.domain.ExchangeRate;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExchangeRateService {
    List<String> getAllCurrencies();
    List<ExchangeRate> getAllRates();
    List<ExchangeRate> getRatesForDate(LocalDate date);
    BigDecimal convert(String currency, BigDecimal amount, LocalDate date);
}