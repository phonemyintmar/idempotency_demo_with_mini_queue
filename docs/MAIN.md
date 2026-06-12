# Idempotency Demo

This is a demonstration of idempotency.

## How it works

- We have a mini queue that acts like a message queue (like Kafka). We push messages to it via scanning from Db directly.
- There is a data seeder api that can be called to seed data into the database. It will generate random transactions and insert it into the database.
- We also have an injector api that will inject duplicate transactions into the queue intentionally to stimulate duplicate transactions from the queue.
- There is  handler that will scan the queue and poll every 10 seconds. It will read the messages from the queue and process them.
- The way we implemented idempotency is that we have an idempontncy table with the name processed_transactions, whenever we pushed to the queue, we generate a idempotencyKey and send it.
- On the consumer side, we will have a @transactional method where we ensure that the processing of the message is atomic. 
- We add to the processed_transactions to the table as part of the transaction, so after saving transactions, we also add to processed_transactions. We insert into processed_transactions if and only if transaction is also saved successfully.
- When another message comes in we check idempotencyKey exist first in the processed_transactions, if it does, we will skip processing. Because idempotencyKey is inserted if and only if transaction is processed and saved into the database, having idempotencyKey also means the transaction has been processed.

## Improvements that can be made

- Now the scanners and handlers and scheduled and use only one thread, we can make it parallel and leverage virtual threads and make it threadsafe as well.
- In scanner though, we used parallel stream, so when adding, they will be processing parallel.