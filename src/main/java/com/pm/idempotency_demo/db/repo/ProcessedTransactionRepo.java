package com.pm.idempotency_demo.db.repo;

import com.pm.idempotency_demo.db.model.ProcessedTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ProcessedTransactionRepo extends JpaRepository<ProcessedTransaction,String> {

    @Query(value = "Select * from processed_transaction limit 5", nativeQuery = true)
    List<ProcessedTransaction> getFirst5();
}
