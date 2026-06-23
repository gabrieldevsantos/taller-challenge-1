package com.taller.charges;

import java.util.logging.Logger;

@Service
class AuditLog {
    private static final Logger log = Logger.getLogger(AuditLog.class.getName());

    public void logCharge(Charge charge, String customerEmail, String cardToken) {
        log.info(String.format(
                "audit charge=%s amount=%s %s email=%s card=%s at=%s",
                charge.id(), charge.amount(), charge.currency(),
                customerEmail, cardToken, charge.createdAt()
        ));
    }
}
