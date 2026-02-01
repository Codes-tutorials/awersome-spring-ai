package com.example.functioncalling.functions;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Description;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.function.Function;

@Configuration
public class FunctionConfig {

    public record WeatherRequest(String city) {
    }

    public record WeatherResponse(String city, double temperature, String condition, String unit) {
    }

    public record CalculatorRequest(String operation, double a, double b) {
    }

    public record CalculatorResponse(String operation, double a, double b, double result) {
    }

    public record DateTimeRequest(String timezone) {
    }

    public record DateTimeResponse(String timezone, String dateTime, String formatted) {
    }

    @Bean
    @Description("Get the current weather for a given city. Returns temperature and conditions.")
    public Function<WeatherRequest, WeatherResponse> getWeather() {
        return request -> {
            // Simulated weather data - in production, call a real weather API
            Map<String, double[]> weatherData = Map.of(
                    "new york", new double[] { 22.5, 1 },
                    "london", new double[] { 15.0, 2 },
                    "tokyo", new double[] { 28.0, 0 },
                    "paris", new double[] { 18.0, 1 },
                    "sydney", new double[] { 25.0, 0 });

            String[] conditions = { "Sunny", "Cloudy", "Rainy" };
            String city = request.city().toLowerCase();
            double[] data = weatherData.getOrDefault(city, new double[] { 20.0, 0 });

            return new WeatherResponse(
                    request.city(),
                    data[0],
                    conditions[(int) data[1]],
                    "Celsius");
        };
    }

    @Bean
    @Description("Perform mathematical calculations. Supports operations: add, subtract, multiply, divide, power")
    public Function<CalculatorRequest, CalculatorResponse> calculate() {
        return request -> {
            double result = switch (request.operation().toLowerCase()) {
                case "add" -> request.a() + request.b();
                case "subtract" -> request.a() - request.b();
                case "multiply" -> request.a() * request.b();
                case "divide" -> request.b() != 0 ? request.a() / request.b() : Double.NaN;
                case "power" -> Math.pow(request.a(), request.b());
                default -> throw new IllegalArgumentException("Unknown operation: " + request.operation());
            };
            return new CalculatorResponse(request.operation(), request.a(), request.b(), result);
        };
    }

    @Bean
    @Description("Get the current date and time for a given timezone")
    public Function<DateTimeRequest, DateTimeResponse> getCurrentDateTime() {
        return request -> {
            LocalDateTime now = LocalDateTime.now();
            return new DateTimeResponse(
                    request.timezone() != null ? request.timezone() : "UTC",
                    now.toString(),
                    now.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy 'at' h:mm a")));
        };
    }
}
