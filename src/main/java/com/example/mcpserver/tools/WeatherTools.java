package com.example.mcpserver.tools;

import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

@Service
public class WeatherTools {

    @McpTool(name = "getWeather",
            description = "Obtiene información meteorológica simulada de una ciudad. Úsala para conocer el clima y la temperatura.")
    public WeatherResponse getWeather(
            @McpToolParam(description = "Nombre de la ciudad, por ejemplo Lima", required = true)
            String city) {

        String normalizedCity = city == null ? "" : city.trim();
        int temperature = switch (normalizedCity.toLowerCase()) {
            case "lima" -> 22;
            case "cusco" -> 12;
            case "arequipa" -> 19;
            case "piura" -> 30;
            default -> 20;
        };
        String condition = temperature >= 28 ? "soleado" :
                temperature <= 14 ? "frío y parcialmente nublado" :
                        "templado y parcialmente nublado";

        return new WeatherResponse(normalizedCity, temperature, condition,
                "Información simulada para fines demostrativos");
    }

    @McpTool(name = "suggestClothing",
            description = "Recomienda qué ropa usar en una ciudad según su temperatura en grados Celsius.")
    public ClothingResponse suggestClothing(
            @McpToolParam(description = "Nombre de la ciudad", required = true) String city,
            @McpToolParam(description = "Temperatura en grados Celsius", required = true) int temperatureCelsius) {

        String recommendation;
        if (temperatureCelsius >= 28) {
            recommendation = "Usa ropa ligera, prendas frescas, lentes de sol y protector solar.";
        } else if (temperatureCelsius >= 20) {
            recommendation = "Usa ropa cómoda y ligera. Lleva una casaca delgada por si refresca.";
        } else if (temperatureCelsius >= 15) {
            recommendation = "Usa pantalón, polo y una casaca o chompa ligera.";
        } else {
            recommendation = "Usa ropa abrigadora, chompa, casaca y considera una bufanda.";
        }
        return new ClothingResponse(city, temperatureCelsius, recommendation);
    }

    public record WeatherResponse(String city, int temperatureCelsius, String condition, String source) {}
    public record ClothingResponse(String city, int temperatureCelsius, String recommendation) {}
}
