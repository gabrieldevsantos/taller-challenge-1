package com.taller.charges;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ChargesController {

    private final ChargesService service;
    private final ChargeStore store;

    public ChargesController(ChargesService service, ChargeStore store) {
        this.service = service;
        this.store = store;
    }

    @PostMapping("/charges")
    public ResponseEntity<Charge> createCharge(@RequestBody ChargeRequest req) {
        if (req.idempotencyKey() == null || req.idempotencyKey().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        Charge charge = service.createCharge(req);
        return ResponseEntity.status(201).body(charge);
    }

    @GetMapping("/charges")
    public ResponseEntity<Charge> getCharge(@RequestHeader("charge-id") @NotNull String id) {
        Charge c = store.findById(id);
        return c == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(c);
    }

    @GetMapping("/customers/search")
    public ResponseEntity<List<Charge>> searchCustomers(@RequestParam String email) {
        // Quick lookup by email for the support team
        return ResponseEntity.ok(store.findByEmail(email));
    }
}
