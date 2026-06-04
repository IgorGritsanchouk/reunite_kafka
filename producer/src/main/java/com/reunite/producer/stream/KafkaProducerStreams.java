package com.reunite.producer.stream;

import com.reunite.producer.model.RiderLocation;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.integration.support.MessageBuilder;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageHeaders;
import org.springframework.util.MimeTypeUtils;

import java.util.Random;
import java.util.function.Supplier;

@Configuration
public class KafkaProducerStreams {

    @Bean   // supplier functional interface is treated as producer of continuous messages
    public Supplier<RiderLocation> sendRiderLocation() {

        Random random= new Random();

        return () -> {
            String riderId= "Maidenhead-Rider-" + random.nextInt(20);
            RiderLocation location= new RiderLocation( riderId, 51.5228, 0.7199);
            System.out.println("Sending: " + location.getRiderId());
            return location;
        };
    }

    @Bean   // supplier functional interface is treated as producer of continuous messages
    public Supplier<Message<String>> sendRiderStatus() {

        Random random= new Random();

        return () -> {
            String riderId= "Maidenhead-Rider-" + random.nextInt(20);
            String status= random.nextBoolean() ? "ride started" : "ride completed";

            System.out.println("Rider status: " + status);
            return MessageBuilder.withPayload(riderId + ":" + status)
                    .setHeader(KafkaHeaders.KEY, riderId.getBytes())
                    .setHeader(MessageHeaders.CONTENT_TYPE, MimeTypeUtils.TEXT_PLAIN)
                    .build();
        };
    }

}
