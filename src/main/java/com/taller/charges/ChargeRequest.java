package com.taller.charges;

import java.math.BigDecimal;

public record ChargeRequest(
        String idempotencyKey,
        BigDecimal amount,
        String currency,
        String customerEmail,
        String cardToken
) {}
