package com.reunite.consumer;

import com.reunite.consumer.model.RiderLocation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.function.Consumer;

@Configuration
public class KafkaConsumerStream {

    @Bean
    public Consumer<RiderLocation> processRiderLocation() {

        return location -> {
            System.out.println("Received LOCATION: " + location.getRiderId() +
                    " @ " + location.getLatitude() + " , "+ location.getLongitude());
        };
    }

    @Bean
    public Consumer<String> processRiderStatus() {

        return status -> {
            System.out.println("Received STATUS: " + status);
        };
    }

}
