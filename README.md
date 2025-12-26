# Multi-Vendor Marketplace & Financial Ledger System

A high-consistency backend engine built with **Java** and **Spring Boot** designed to handle split-revenue logic for marketplaces.

## 🚀 Key Features
- **Automated Revenue Splitting**: Automatically calculates 80% Vendor / 20% Platform splits for every transaction.
- **Double-Entry Ledger**: Every payment is recorded as a unique ledger entry to ensure financial auditability.
- **Mock Service Pattern**: Implemented simulated payment gateway responses to test system reliability without external API dependencies.
- **In-Memory H2 Database**: Fast, reliable data persistence for development and testing.

## 🛠️ Technology Stack
- **Language**: Java 21
- **Framework**: Spring Boot 3.x
- **Database**: H2 (In-Memory) / Spring Data JPA
- **API Style**: RESTful

## 📈 How It Works
1. User hits the `/api/payments/create-intent` endpoint.
2. The system simulates a successful Stripe transaction.
3. The engine creates two distinct ledger entries: one for the seller and one for the platform fee.
4. Data can be retrieved via the `/api/payments/history` endpoint.
   ![System Diagram](mkl_system_design.png)
