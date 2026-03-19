package com.payment.system.fraud;

import com.payment.system.model.Transaction;

public class FraudDetectionService {

    public boolean isFraud(Transaction txn) {
        if (txn.getAmount() > 10000) return true;
        if (txn.getUser().equalsIgnoreCase("fraud_user")) return true;
        return false;
    }
}