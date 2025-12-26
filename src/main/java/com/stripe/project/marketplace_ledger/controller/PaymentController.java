package com.stripe.project.marketplace_ledger.controller;

import com.stripe.project.marketplace_ledger.model.LedgerEntry;
import com.stripe.project.marketplace_ledger.model.LedgerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @GetMapping("/platform-revenue")
    public String getPlatformRevenue() {
        List<LedgerEntry> entries = ledgerRepository.findAll();

        // Logic to sum up only the rows labeled "PLATFORM_REVENUE"
        BigDecimal total = entries.stream()
                .filter(e -> "PLATFORM_REVENUE".equals(e.getAccountName()))
                .map(LedgerEntry::getAmount) // This uses the getter you just created!
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return "Total Platform Commission: $" + total;
    }

    @GetMapping("/refund")
    public String refundPayment(@RequestParam String transactionId) {
        // 1. Find the original payment (in a real app, we'd search the DB)
        // 2. We record 'Negative' entries to show money leaving accounts
        BigDecimal refundAmount = new BigDecimal("-100.00"); // Negative for refund

        ledgerRepository.save(new LedgerEntry("VENDOR_ACCOUNT", refundAmount.multiply(new BigDecimal("0.8")), transactionId));
        ledgerRepository.save(new LedgerEntry("PLATFORM_REVENUE", refundAmount.multiply(new BigDecimal("0.2")), transactionId));

        return "REFUND PROCESSED for ID: " + transactionId;
    }

    @GetMapping("/history")
    public List<LedgerEntry> getTransactionHistory() {
        // This tells the database: "Find all rows in the Ledger table and send them back"
        return ledgerRepository.findAll();
    }

    @Autowired
    private LedgerRepository ledgerRepository;

    @GetMapping("/create-intent")
    public String createIntent(@RequestParam Double totalAmount) {
        // 1. Simulate Stripe Success
        String mockStripeId = "pi_mock_" + System.currentTimeMillis();

        // 2. Calculate the Split (80% to Vendor, 20% to us)
        BigDecimal vendorShare = BigDecimal.valueOf(totalAmount * 0.8);
        BigDecimal platformShare = BigDecimal.valueOf(totalAmount * 0.2);

        // 3. Record in our Ledger (Double Entry)
        ledgerRepository.save(new LedgerEntry("VENDOR_ACCOUNT", vendorShare, mockStripeId));
        ledgerRepository.save(new LedgerEntry("PLATFORM_REVENUE", platformShare, mockStripeId));

        return "SUCCESS! Total: $" + totalAmount +
                " | Vendor earned: $" + vendorShare +
                " | Platform fee: $" + platformShare +
                " | Stripe ID: " + mockStripeId;
    }
}