package com.pm.idempotency_demo.payload;

import java.time.OffsetDateTime;

public record TestPayload<T>(
        String txnId,
        T data,
        OffsetDateTime timeStamp
) {
}
