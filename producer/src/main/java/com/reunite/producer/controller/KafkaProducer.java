package com.reunite.producer.controller;
// request param option did not work for some reason. Commented out for now.
//import com.reunite.producer.model.RiderLocation;
//import org.springframework.kafka.core.KafkaTemplate;
//import org.springframework.web.bind.annotation.*;
//
//@RestController
//@RequestMapping("/api")
public class KafkaProducer {
//
//    private final KafkaTemplate<String, String> kafkaTemplate;
//
//    public KafkaProducer(KafkaTemplate<String, String> kafkaTemplate) {
//        this.kafkaTemplate = kafkaTemplate;
//    }
//
//    @GetMapping("/test")
//    public String getTest(){
//
//        System.out.println("TEST via GET ");
//        //kafkaTemplate.send("reunite-topic", message);
//        return "Get Mapping test: Hello Kafka";
//    }
//
//    @PostMapping("/send")
//    public String sendMessageRp(@RequestParam String message) {
//        System.out.println("Sending message via POST ");
//        kafkaTemplate.send("reunite-topic", message);
//        return "Message sent: " + message;
//    }
//
//    @PostMapping("/send-rb")
//    public String sendMessageRequestBody(@RequestBody String message) {
//
//        System.out.println("Sending message via POST request body: "+ message);
//        kafkaTemplate.send("reunite-topic", message);
//
//        return "Message sent: " + message;
//    }
//
//
}
