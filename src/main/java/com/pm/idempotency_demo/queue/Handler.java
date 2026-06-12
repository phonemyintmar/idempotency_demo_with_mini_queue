package com.pm.idempotency_demo.queue;

import com.pm.idempotency_demo.db.model.ProcessedTransaction;
import com.pm.idempotency_demo.db.model.Student;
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
import java.util.Optional;


@Component
@Slf4j
@RequiredArgsConstructor
public class Handler {

    private final MessageQueue messageQueue;

    private final ProcessedTransactionRepo processedTransactionRepo;

    private final TransactionRepo transactionRepo;

    // get scan rate and handle rate from config or db, if db,
    // we can manually do threadpool task scheduler if hard to inject into annotations.
    @Scheduled(fixedRate = 6000)
    public void pollAndExecute() {
        if(messageQueue.isEmpty()) {
            log.info("No messages to process");
            return;
        }
        TestPayload<Transaction> payload = messageQueue.poll();
        if(processedTransactionRepo.existsById(payload.txnId())) {
            log.info("Transaction already executed for transactionId {}, and queId {}", payload.data().getTxnId(), payload.txnId());
            return;
        }
        log.info("Executing for the transaction {}", payload.data().getTxnId());
        execute(payload);
    }

    @Transactional
    private void execute(TestPayload<Transaction> payload){
        // do business logic

        // save results
        Optional<Transaction> transactionOpt = transactionRepo.findById(payload.data().getTxnId());
        transactionOpt.ifPresent(transaction -> {
            transaction.setProcessedAt(OffsetDateTime.now());
            transaction.setStatus(Transaction.Status.COMPLETED);
            transactionRepo.save(transaction);
        });

        ProcessedTransaction processedTransaction = new ProcessedTransaction();
        processedTransaction.setId(payload.txnId());
        processedTransaction.setTransactionId(payload.data().getTxnId());
        processedTransaction.setProcessedAt(OffsetDateTime.now());

        processedTransaction.setStatus(ProcessedTransaction.Status.SUCCESS); // now we stimulate success, update according to transc logic
        processedTransactionRepo.save(processedTransaction);



    }
}
