package com.crewmeister.cmcodingchallenge.service;
import com.crewmeister.cmcodingchallenge.domain.ExchangeRate;
import com.crewmeister.cmcodingchallenge.repository.ExchangeRateRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import javax.persistence.EntityNotFoundException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Optional;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ExchangeRateServiceTest {

    @Mock
    private ExchangeRateRepository repository;

    @InjectMocks
    private ExchangeRateServiceImpl service;

    @Test
    void testConversionLogic() {
        LocalDate date = LocalDate.of(2023, 1, 1);
        ExchangeRate rate = ExchangeRate.builder()
                .currency("USD")
                .rate(new BigDecimal("1.2"))
                .date(date)
                .build();
        when(repository.findByDateAndCurrency(date, "USD")).thenReturn(Optional.of(rate));
        BigDecimal result = service.convert("USD", new BigDecimal("120"), date);
        Assertions.assertEquals(0, new BigDecimal("100").compareTo(result));
    }

    @Test
    void testRateNotFound() {
        LocalDate date = LocalDate.of(2023, 1, 1);
        when(repository.findByDateAndCurrency(date, "XXX")).thenReturn(Optional.empty());
        Assertions.assertThrows(EntityNotFoundException.class, () -> {
            service.convert("XXX", BigDecimal.TEN, date);
        });
    }
}