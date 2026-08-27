package com.jpmc.midascore;

import com.jpmc.midascore.foundation.Balance;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

@Component
public class BalanceQuerier {
    private final RestTemplate restTemplate;

    public BalanceQuerier(RestTemplateBuilder builder) {
        this.restTemplate = builder.build();
    }

    public Balance query(Long userId) {
        String url = "http://localhost:33400/balance?userId=" + userId;
        Balance balance;
        try {
            balance = restTemplate.getForObject(url, Balance.class);
        } catch (RestClientException e) {
            throw new IllegalStateException("Balance request failed for userId " + userId + " (" + url + ")", e);
        }
        if (balance == null) {
            throw new IllegalStateException("Balance endpoint returned an empty body for userId " + userId);
        }
        return balance;
    }
}
