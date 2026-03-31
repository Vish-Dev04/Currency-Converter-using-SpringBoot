package com.example.currency.service;

import com.example.currency.model.ConversionHistory;
import com.example.currency.repository.ConversionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.web.client.RestTemplate;
import java.util.Map;

@Service
public class CurrencyService {

    @Autowired
    private ConversionRepository repository;

    public List<ConversionHistory> getHistory() {
        return repository.findAll();
    }

   public double convert(String from, String to, double amount) {

    String url = "https://api.exchangerate-api.com/v4/latest/" + from;

    RestTemplate restTemplate = new RestTemplate();
    Map<String, Object> response = restTemplate.getForObject(url, Map.class);

    if (response == null) {
        throw new RuntimeException("Failed to fetch exchange rates");
    }

    Map<String, Object> rates = (Map<String, Object>) response.get("rates");

    double rate = Double.parseDouble(rates.get(to).toString());
    double convertedAmount = amount * rate;

    ConversionHistory history = new ConversionHistory();
    history.setFromCurrency(from);
    history.setToCurrency(to);
    history.setAmount(amount);
    history.setConvertedAmount(convertedAmount);
    history.setRate(rate);
    history.setDate(LocalDateTime.now());

    repository.save(history);

    return convertedAmount;
}
}

