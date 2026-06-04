package com.reunite.producer.controller;

import com.reunite.producer.model.RiderLocation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api-v1")
public class KafkaProducerRiderLocation {

    private final KafkaTemplate<String, RiderLocation> kafkaTemplate;

    public KafkaProducerRiderLocation(KafkaTemplate<String, RiderLocation> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @GetMapping("/test")
    public String getTest(){
       //log.info("... Simple GET test  ...");
        System.out.println("... Simple GET test  ...");
        return "Get Mapping test: Hello Kafka";
    }

    @PostMapping("/send")
    public String sendMessageRequestBody(@RequestBody String message) {

        log.info("Send message via POST: {message}");
        System.out.println("Send message via POST: " + message);

        //RiderLocation location= new RiderLocation("Rider-Maidenhead-123", Double.valueOf(51.5228), Double.valueOf(0.7199));

        RiderLocation location= RiderLocation.builder()
                .riderId("Rider-Maidenhead-123")
                .latitude(Double.valueOf(51.5228))
                .longitude(Double.valueOf(0.7199))
                .build();

        //Maidenhead is located at: Latitude: 51.5228°N Longitude: 0.7199°W
        //RiderLocation location= new RiderLocation("Rider-Maidenhead-123",  Double.valueOf(51.5228),  Double.valueOf(0.7199));
        kafkaTemplate.send(
                "reunite-topic-new",
                location.getRiderId(),
                location);
        return "Message sent: " + location.getRiderId();
    }

}
