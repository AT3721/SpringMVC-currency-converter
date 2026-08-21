package org.example.currencyconverter.service;

import org.springframework.stereotype.Service;
import java.util.HashMap;
import java.util.Map;

@Service
public class CurrencyServiceImpl implements CurrencyService {

    private final Map<String, Double> ratesToUSD = new HashMap<>();

    public CurrencyServiceImpl() {
        ratesToUSD.put("USD", 1.0);
        ratesToUSD.put("VND", 25400.0);
        ratesToUSD.put("EUR", 0.92);
        ratesToUSD.put("JPY", 149.5);
    }

    @Override
    public double convert(String fromCurrency, String toCurrency, double amount) {
        double amountInUSD = amount / ratesToUSD.get(fromCurrency);
        double result = amountInUSD * ratesToUSD.get(toCurrency);
        return Math.round(result * 100.0) / 100.0;
    }
}