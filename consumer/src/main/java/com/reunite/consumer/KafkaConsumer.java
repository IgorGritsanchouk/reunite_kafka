package com.reunite.consumer;

import com.reunite.consumer.model.RiderLocation;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

//@Component
public class KafkaConsumer {

////    @KafkaListener(topics = "reunite-topic")
////    public void listen(String message){
////
////        System.out.println("Received Message: " + message);
////    }
//
////    @KafkaListener(topics = "reunite-topic", groupId = "reunite-group")
////    public void listenConsumer1(String message){
////
////        System.out.println("Con1. - Received Message: " + message);
////    }
////
////    @KafkaListener(topics = "reunite-topic", groupId = "reunite-group")
////    public void listenConsuner2(String message){
////
////        System.out.println("Con2. - Received Message: " + message);
////    }
//
//    // listening to a new topic and
//    @KafkaListener(topics = "reunite-topic-new", groupId = "reunite-group-location")
//    public void listenRiderLocation(RiderLocation location){
//
//        System.out.println("RL3. - Received Message: " + location.getRiderId() +
//                " : "+ location.getLatitude()+ " : "+ location.getLongitude() );
//    }
//

}
