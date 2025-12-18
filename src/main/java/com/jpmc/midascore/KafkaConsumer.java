package com.jpmc.midascore;

import com.jpmc.midascore.foundation.Transaction;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

// create KafkaConsumer class with basic spring bean
@Component
public class KafkaConsumer {

    // create Kafka listener
    @KafkaListener(topics = "${general.kafka-topic}")
    public void receive(Transaction transaction){
        System.out.println("Received Transaction: " + transaction);
    }
}
