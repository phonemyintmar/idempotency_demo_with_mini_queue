package com.pm.idempotency_demo.db.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.OffsetDateTime;

@Entity
@Table(name = "processed_transaction")
@Getter
@Setter
public class ProcessedTransaction {

    @Id
    private String id;

    private String transactionId;

    private OffsetDateTime processedAt;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status {
        SUCCESS, FAILED // This is the transaction status, not a processing status. processing status is in transaction table.
    }

}
