package com.pm.idempotency_demo.demo;

import com.pm.idempotency_demo.db.model.Transaction;
import com.pm.idempotency_demo.db.repo.ProcessedTransactionRepo;
import com.pm.idempotency_demo.db.repo.TransactionRepo;
import com.pm.idempotency_demo.payload.TestPayload;
import com.pm.idempotency_demo.queue.MessageQueue;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Component
@Slf4j
@RequiredArgsConstructor
/**
 *
 * This class is to stimulate having duplicate transactions in the queue,
 * we will inject duplication queues from the db into the queue directly to stimulate.
 *
 */
public class Injector {
        private final ProcessedTransactionRepo repo;

        private final TransactionRepo transactionRepo;

        private final MessageQueue queue;

        public void inject(){
            log.info("Injecting transactions...");
                repo.getFirst5().forEach(processedTransaction -> {
                    Transaction transaction = new Transaction();
                    transaction.setTxnId("Injected");
                    // This is injected stimulation so we don't want to hit db again and inject the real transaction Object.

                    TestPayload<Transaction> payload = new TestPayload<Transaction>(
                            processedTransaction.getId(),
                            transaction,
                            OffsetDateTime.now()
                    );
                    queue.addToQueue(payload);
                });
        }
}
