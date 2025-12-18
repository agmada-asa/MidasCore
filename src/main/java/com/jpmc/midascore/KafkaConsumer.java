package com.jpmc.midascore;

import com.jpmc.midascore.entity.TransactionRecord;
import com.jpmc.midascore.entity.UserRecord;
import com.jpmc.midascore.foundation.Incentive;
import com.jpmc.midascore.foundation.Transaction;
import com.jpmc.midascore.repository.TransactionRepository;
import com.jpmc.midascore.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

// create KafkaConsumer class with basic spring bean
@Component
public class KafkaConsumer {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    // create Kafka listener
    @KafkaListener(topics = "${general.kafka-topic}")
    public void receive(Transaction transaction){
        UserRecord sender = userRepository.findById(transaction.getSenderId()).orElse(null);
        UserRecord recipient = userRepository.findById(transaction.getRecipientId()).orElse(null);

        if(sender != null && recipient != null && sender.getBalance() >= transaction.getAmount()){ // valid transaction
            float amount = transaction.getAmount();

            // get the incentive for this transaction
            RestTemplate restTemplate = new RestTemplate();
            Incentive incentive = restTemplate.postForObject("http://localhost:8080/incentive", transaction, Incentive.class);

            // update the balances of the senders and recipients
            sender.setBalance(sender.getBalance() - amount);
            userRepository.save(sender);

            // add the amount and incentive to the recipient
            recipient.setBalance(recipient.getBalance() + amount + incentive.getAmount());
            userRepository.save(recipient);

            // create a record of the transaction and update the transaction repository
            TransactionRecord transactionRecord = new TransactionRecord(amount, sender, recipient);
            transactionRepository.save(transactionRecord);

            // log balances
            System.out.println("Sender: " + sender.getName() + " Balance: " + sender.getBalance());
            System.out.println("Recipient: " + recipient.getName() + " Balance: " + recipient.getBalance() + "\n\n");
        }
    }
}
