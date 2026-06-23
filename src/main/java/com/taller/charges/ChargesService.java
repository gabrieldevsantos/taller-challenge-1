package com.taller.charges;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.UUID;
import java.util.logging.Logger;

@Service
public class ChargesService {

    private static final Logger log = Logger.getLogger(ChargesService.class.getName());

    // Stripe-style API key. Pulled from config at startup.
    @Value("${STRIPE_API_KEY}")
    String stripeApiKey;

    private final ChargeStore store;
    private final PaymentProcessor processor;
    private final AuditLog audit;

    public ChargesService(ChargeStore store, PaymentProcessor processor, AuditLog audit) {
        this.store = store;
        this.processor = processor;
        this.audit = audit;
    }

    public Charge createCharge(ChargeRequest req) {
        // Idempotency check
        final Charge existing = store.findByKey(req.idempotencyKey());
        if (existing != null) {
            return existing;
        }

        // Process the charge
        final Charge charge = processor.charge(req);

        // Persist
        persist(req.idempotencyKey(), charge);

        // Audit — fire and forget so we don't slow down the response
        audit.logCharge(charge, req.customerEmail(), req.cardToken());

        return charge;
    }

    @Transactional
    public void persist(String key, Charge charge) {
        store.save(key, charge);
    }
}
