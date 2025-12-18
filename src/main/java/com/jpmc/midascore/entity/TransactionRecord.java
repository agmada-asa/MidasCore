package com.jpmc.midascore.entity;

import jakarta.persistence.*;

@Entity
public class TransactionRecord {
    @Id
    @GeneratedValue()
    private Long id;

    // define many-to-one relationships between the transaction record and senders and recievers
    @ManyToOne
    @JoinColumn(name = "sender_id")
    private UserRecord sender;

    @ManyToOne
    @JoinColumn(name = "recipient_id")
    private UserRecord recipient;

    @Column (nullable = false)
    private float amount;

    protected TransactionRecord() {
    }

    public TransactionRecord(float amount, UserRecord sender, UserRecord recipient) {
        this.amount = amount;
        this.sender = sender;
        this.recipient = recipient;
    }

    // getters and setters
    public Long getId() { return id; }

    public UserRecord getSender() { return sender; }

    public void setSender(UserRecord sender) { this.sender = sender; }

    public UserRecord getRecipient() { return recipient; }

    public void setRecipient(UserRecord receiver) { this.recipient = receiver; }

}
