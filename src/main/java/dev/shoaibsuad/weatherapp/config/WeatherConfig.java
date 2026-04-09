package dev.shoaibsuad.weatherapp.config;

import dev.shoaibsuad.weatherapp.service.GreetingService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

@Configuration
public class WeatherConfig {
    @Value("${app.message}")
    private String appMessage;

    @Bean
    @Profile("summer")
    public GreetingService summerGreetingService() {
        return () -> appMessage;
    }
    @Bean
    @Profile("winter")
    public GreetingService winterGreetingService() {
        return () -> appMessage;
    }
}
