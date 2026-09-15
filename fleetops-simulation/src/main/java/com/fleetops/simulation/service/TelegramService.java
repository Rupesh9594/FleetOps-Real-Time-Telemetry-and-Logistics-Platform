package com.fleetops.simulation.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TelegramService {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.chat.id}")
    private String chatId;

    private final RestTemplate restTemplate;

    public TelegramService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public String sendMessage(String message) {

        try {

            String url =
                    "https://api.telegram.org/bot"
                            + botToken
                            + "/sendMessage";

            org.springframework.util.MultiValueMap<String, String> body =
                    new org.springframework.util.LinkedMultiValueMap<>();

            body.add("chat_id", chatId);
            body.add("text", message);

            return restTemplate.postForObject(
                    url,
                    body,
                    String.class
            );

        } catch (Exception e) {

            return "Telegram Error: " + e.getMessage();
        }
    }
}
