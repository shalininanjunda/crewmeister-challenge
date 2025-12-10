package com.crewmeister.cmcodingchallenge.service;

import com.crewmeister.cmcodingchallenge.domain.ExchangeRate;
import com.crewmeister.cmcodingchallenge.repository.ExchangeRateRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.math.MathContext;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ExchangeRateServiceImpl implements ExchangeRateService {

    private final ExchangeRateRepository repository;

    @Override
    public List<String> getAllCurrencies() {
        return repository.findDistinctCurrencies();
    }

    @Override
    public List<ExchangeRate> getAllRates() {
        return repository.findAll();
    }

    @Override
    public List<ExchangeRate> getRatesForDate(LocalDate date) {
        return repository.findByDate(date);
    }

    @Override
    public BigDecimal convert(String currencyCode, BigDecimal amount, LocalDate date) {
        ExchangeRate exchangeRate = repository.findByDateAndCurrency(date, currencyCode.toUpperCase())
                .orElseThrow(() -> new EntityNotFoundException(
                        String.format("No exchange rate found for currency %s on date %s", currencyCode, date)));
        return amount.divide(exchangeRate.getRate(), MathContext.DECIMAL128);
    }
}