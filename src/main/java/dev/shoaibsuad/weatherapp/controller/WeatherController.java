package dev.shoaibsuad.weatherapp.controller;

import dev.shoaibsuad.weatherapp.service.GreetingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()
@RequiredArgsConstructor
public class WeatherController {
    private final GreetingService greetingService;

    @GetMapping("/weather")
    public String getWeatherMessage() {
        return greetingService.getMessage();
    }
}
