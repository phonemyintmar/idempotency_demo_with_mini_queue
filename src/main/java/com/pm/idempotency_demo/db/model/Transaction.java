package com.pm.idempotency_demo.db.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.OffsetDateTime;

@Entity
@Table(name = "transaction")
@Data
public class Transaction {

    @Id
    private String txnId;

    private String studentId;

    private Double amount;

    private OffsetDateTime processedAt;

    @Enumerated(EnumType.STRING)
    private Status status;

    public enum Status { // we should not rely on this.
        PENDING, COMPLETED, PROCESSING
    }
}
