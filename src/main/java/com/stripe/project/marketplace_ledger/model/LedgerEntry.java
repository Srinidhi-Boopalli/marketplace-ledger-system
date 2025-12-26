package com.stripe.project.marketplace_ledger.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "ledger")
public class LedgerEntry {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String accountName; // e.g., "VENDOR_A" or "PLATFORM_REVENUE"
    private BigDecimal amount;
    private String transactionId; // The ID we get from our "Mock" Stripe
    private LocalDateTime createdAt;

    public String getAccountName() {
        return accountName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    // Standard constructor
    public LedgerEntry() {}

    public LedgerEntry(String accountName, BigDecimal amount, String transactionId) {
        this.accountName = accountName;
        this.amount = amount;
        this.transactionId = transactionId;
        this.createdAt = LocalDateTime.now();
    }


    // Getters and Setters (IntelliJ can generate these: Right-click -> Generate -> Getter and Setter)
}