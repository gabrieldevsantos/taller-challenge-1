package com.taller.charges;

import java.time.Instant;
import java.util.UUID;

@Service
class PaymentProcessor {
    public Charge charge(ChargeRequest req) {
        // Simulate latency talking to the processor
        try { Thread.sleep(250); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        String id = "ch_" + UUID.randomUUID().toString().replace("-", "").substring(0, 16);
        return new Charge(id, req.amount(), req.currency(), req.customerEmail(), ChargeStatus.succeeded, Instant.now());
    }
}
