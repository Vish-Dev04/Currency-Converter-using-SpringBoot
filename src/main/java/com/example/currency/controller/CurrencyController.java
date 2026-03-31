package com.example.currency.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.currency.model.ConversionHistory;
import com.example.currency.service.CurrencyService;

@RestController
@RequestMapping("/currency")
public class CurrencyController {

    @Autowired
    private CurrencyService service;

    @GetMapping("/history")
    public List<ConversionHistory> getHistory(){
        return service.getHistory();
    }

    @PostMapping("/convert")
    public double convert(@RequestParam String from,
                          @RequestParam String to,
                          @RequestParam double amount) {

        return service.convert(from, to, amount);
    }
}