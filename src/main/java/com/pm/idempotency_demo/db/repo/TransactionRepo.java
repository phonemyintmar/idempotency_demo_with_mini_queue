package com.pm.idempotency_demo.db.repo;

import com.pm.idempotency_demo.db.model.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.stream.Stream;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction,String> {

    @Query(value = "Select * from transaction where status = 'PENDING'", nativeQuery = true)
    Stream<Transaction> getPendingTransactions();
}
