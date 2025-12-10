package com.crewmeister.cmcodingchallenge.repository;
import com.crewmeister.cmcodingchallenge.domain.ExchangeRate;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface ExchangeRateRepository extends JpaRepository<ExchangeRate, Long> {

    List<ExchangeRate> findByDate(LocalDate date);

    Optional<ExchangeRate> findByDateAndCurrency(LocalDate date, String currency);

    @Query("SELECT DISTINCT e.currency FROM ExchangeRate e")
    List<String> findDistinctCurrencies();
}