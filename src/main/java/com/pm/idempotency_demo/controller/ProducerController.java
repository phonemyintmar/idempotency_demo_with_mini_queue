package com.pm.idempotency_demo.controller;

import com.pm.idempotency_demo.demo.Injector;
import com.pm.idempotency_demo.demo.Seeder;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
/**
 *
 * This is to act as a producer, we have three endpoints
 * a ping pong to test
 * a seeding api to add data for normal processing and check the queue work, and
 * an injecting api to stimulate duplicate records. (duplicate records should not update the database)
 *
 */
public class ProducerController {

    private final Seeder dataSeeder;

    private final Injector injector;

    @GetMapping("/ping")
    public String ping(){
        return "pong";
    }

    @GetMapping("/seed-normal")
    public ResponseEntity<String> seed() {
        dataSeeder.seedTransactions();
        return ResponseEntity.ok("20 transactions seeded");
    }

    @GetMapping("/inject")
    public ResponseEntity<String> inject() {
        injector.inject();
        return ResponseEntity.ok("Injected transactions");
    }
}
