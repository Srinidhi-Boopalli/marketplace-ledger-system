package com.stripe.project.marketplace_ledger.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LedgerRepository extends JpaRepository<com.stripe.project.marketplace_ledger.model.LedgerEntry, Long> {
}