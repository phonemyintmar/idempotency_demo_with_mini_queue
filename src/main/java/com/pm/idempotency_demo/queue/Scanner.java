package com.pm.idempotency_demo.queue;

import com.pm.idempotency_demo.db.model.ProcessedTransaction;
import com.pm.idempotency_demo.db.model.Transaction;
import com.pm.idempotency_demo.db.repo.ProcessedTransactionRepo;
import com.pm.idempotency_demo.db.repo.TransactionRepo;
import com.pm.idempotency_demo.payload.TestPayload;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.UUID;
import java.util.stream.Stream;

@Slf4j
@Component
@RequiredArgsConstructor
public class Scanner {

    private final TransactionRepo transactionRepo;

    private final MessageQueue messageQueue;

    private final ProcessedTransactionRepo processedTransactionRepo;

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void scanStudents() {
        //Scan
        try(Stream<Transaction> transStream = transactionRepo.getPendingTransactions()) {
            transStream.parallel().forEach(transaction -> {
                log.info("Processing for transaction {}", transaction.getTxnId());
                String idempotencyKey = UUID.randomUUID().toString();

                // Update status
                transaction.setStatus(Transaction.Status.PROCESSING);
                transactionRepo.save(transaction);

                TestPayload<Transaction> payload = new TestPayload<>(
                        idempotencyKey,
                        transaction,
                        OffsetDateTime.now()
                );
                messageQueue.addToQueue(payload);
            });
        } catch (Exception e){
            log.info("Error tat {}", e.getMessage());
        }
    }
}
