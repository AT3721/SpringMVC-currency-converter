package org.example.currencyconverter.controller;

import org.example.currencyconverter.service.CurrencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Arrays;
import java.util.List;

@Controller
public class CurrencyController {

    @Autowired
    private CurrencyService currencyService;

    private final List<String> currencies = Arrays.asList("USD", "VND", "EUR", "JPY");

    @GetMapping("/")
    public String showForm(Model model) {
        model.addAttribute("currencies", currencies);
        return "home";
    }

    @PostMapping("/convert")
    public String convert(@RequestParam("amount") double amount,
                          @RequestParam("from") String from,
                          @RequestParam("to") String to,
                          Model model) {

        double result = currencyService.convert(from, to, amount);

        model.addAttribute("currencies", currencies);
        model.addAttribute("amount", amount);
        model.addAttribute("from", from);
        model.addAttribute("to", to);
        model.addAttribute("result", result);

        return "result";
    }
}