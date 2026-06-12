package com.pm.idempotency_demo.demo;

import com.pm.idempotency_demo.db.model.Transaction;
import com.pm.idempotency_demo.db.repo.TransactionRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.IntStream;

@Component
@Slf4j
@RequiredArgsConstructor
public class Seeder {

    private final TransactionRepo transactionRepository;

    public void seedTransactions() {
        List<Transaction> transactions = IntStream.range(0, 20)
                .mapToObj(i -> {
                    Transaction txn = new Transaction();

                    txn.setTxnId(UUID.randomUUID().toString());
                    txn.setStudentId(UUID.randomUUID().toString());
                    txn.setAmount(ThreadLocalRandom.current().nextDouble(100, 5000));

                    txn.setProcessedAt(null);
                    txn.setStatus(Transaction.Status.PENDING);

                    return txn;
                })
                .toList();

        transactionRepository.saveAll(transactions);
    }


}
