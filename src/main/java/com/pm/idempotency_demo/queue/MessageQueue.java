package com.pm.idempotency_demo.queue;

import com.pm.idempotency_demo.db.model.Transaction;
import com.pm.idempotency_demo.payload.TestPayload;
import org.springframework.stereotype.Component;

import java.util.concurrent.ConcurrentLinkedQueue;

@Component
public class MessageQueue {

    private final ConcurrentLinkedQueue<TestPayload<Transaction>> messageQueue = new ConcurrentLinkedQueue<>();

    public void addToQueue(TestPayload<Transaction> payload){
        messageQueue.add(payload);
    }

    public TestPayload<Transaction> poll(){
        return messageQueue.poll();
    }

    public boolean isEmpty(){
        return messageQueue.isEmpty();
    }


}
