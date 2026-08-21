package org.example.currencyconverter.service;

public interface CurrencyService {
    double convert(String fromCurrency, String toCurrency, double amount);
}