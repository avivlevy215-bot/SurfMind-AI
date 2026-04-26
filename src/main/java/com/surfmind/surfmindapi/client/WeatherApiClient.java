package com.surfmind.surfmindapi.client;
import org.springframework.stereotype.Component;
import com.surfmind.model.SurfData;

@Component
public class WeatherApiClient {

    public SurfData getSurfConditions(String spot) {

        // Mock data for now
        return new SurfData(
                1.8,
                "Offshore",
                23
        );
    }
}