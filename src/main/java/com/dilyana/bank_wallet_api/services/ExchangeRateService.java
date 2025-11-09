package com.dilyana.bank_wallet_api.services;

import com.dilyana.bank_wallet_api.dtos.ExchangeRateResponse;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
@RequiredArgsConstructor
public class ExchangeRateService {

    @Value(value = "${api.exchange.rates.access.key}")
    private String apiKey;
    // private final RestTemplate restTemplate;

    public Double getUsdToEurRate(String currency) {

        String urlStr = "https://v6.exchangerate-api.com/v6/" + apiKey + "/latest/" + currency;
        RestTemplate restTemplate = new RestTemplate();

        try {
            ExchangeRateResponse response = restTemplate.getForObject(
                    urlStr,
                    ExchangeRateResponse.class
            );

            if (response == null || response.getConversionRates() == null) {
                throw new EntityNotFoundException("API response was null or missing conversion rates.");
            }

            Double eurRate = response.getConversionRates().get("EUR");

            if (eurRate == null) {
                throw new EntityNotFoundException("EUR rate not found.");
            }

            return eurRate;

        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
