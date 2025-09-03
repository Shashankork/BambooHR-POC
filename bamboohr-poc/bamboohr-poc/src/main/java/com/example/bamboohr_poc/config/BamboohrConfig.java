package com.example.bamboohr_poc.config;

import org.springframework.beans.factory.annotation.Value;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.web.client.RestTemplate;

import lombok.Getter;

import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.*;
@Getter
@Configuration
public class BamboohrConfig {

	
    @Value("${bamboohr.api.key}")
    private String apiKey;

    @Value("${bamboohr.domain}")
    private String domain;

    @Bean
    RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();

        String basicAuth = Base64.getEncoder().encodeToString((apiKey + ":x").getBytes(StandardCharsets.UTF_8));
        ClientHttpRequestInterceptor interceptor = (request, body, execution) -> {
            request.getHeaders().add("Authorization", "Basic " + basicAuth);
            request.getHeaders().add("Accept", "application/json");
            return execution.execute(request, body);
        };

        restTemplate.setInterceptors(List.of(interceptor));
        return restTemplate;
    }
	
	
}
