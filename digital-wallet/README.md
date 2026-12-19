# Digital Wallet & Transaction System

A Java 21 / Spring Boot REST API for wallet registration, deposits, withdrawals, peer-to-peer transfers and transaction history. This is a learning/demo application; it does not connect to banks or move real money.

## Requirements
- Java 21
- Maven 3.9+ (or use the Maven wrapper if you add one)

## Run locally
```bash
mvn spring-boot:run
```
The default profile uses an in-memory H2 database, so no database installation is needed. API docs: http://localhost:8080/swagger-ui.html. H2 console: http://localhost:8080/h2-console (JDBC URL `jdbc:h2:mem:walletdb`, user `sa`, blank password).

## Use MySQL instead
Create a database named `walletdb`, then set environment variables before starting:
```bash
DB_URL='jdbc:mysql://localhost:3306/walletdb?useSSL=false&serverTimezone=UTC'
DB_USERNAME='wallet'
DB_PASSWORD='your-password'
DB_DRIVER='com.mysql.cj.jdbc.Driver'
JWT_SECRET='use-a-long-random-secret-of-at-least-32-characters'
mvn spring-boot:run
```
Alternatively, `docker compose up --build` starts MySQL and the application. Change the example credentials and JWT secret before using outside local development.

## API quick start
Register two users with `POST /api/auth/register`:
```json
{"fullName":"Asha Kumar","email":"asha@example.com","password":"strongpass123"}
```
Login with `POST /api/auth/login` and copy the returned token. Send it on protected endpoints as `Authorization: Bearer <token>`.

- `GET /api/wallet` — wallet and current balance
- `GET /api/wallet/balance` — current balance
- `POST /api/wallet/deposit` — `{"amount":1000.00,"description":"Initial funding"}`
- `POST /api/wallet/withdraw` — `{"amount":100.00,"description":"Cash withdrawal"}`
- `POST /api/wallet/transfer` — `{"recipientEmail":"asha@example.com","amount":50.00,"description":"Shared expense"}`
- `GET /api/wallet/transactions?page=0&size=20` — paginated history

## Consistency and security notes
- Money uses `BigDecimal`, not floating point. Amounts must be positive and have at most two decimal places.
- Service methods run inside database transactions. Transfers lock both wallets in ascending user-ID order, debit and credit in one transaction, and therefore roll back together on failure. `@Version` is also present on wallet rows as an optimistic concurrency safeguard.
- Passwords are BCrypt-hashed. JWT authentication is stateless. Each user can only access their own wallet and transaction history.
- Transaction history has a composite wallet/time index; transaction references are unique.
- Transfer writes two ledger entries sharing one reference: `TRANSFER_OUT` and `TRANSFER_IN`.

## Important limitations before production
This is a portfolio/demo foundation, not production banking software. Deposits are simulated; there is no payment gateway, KYC, regulatory compliance, audit-grade immutable ledger, rate limiting, refresh-token/revocation flow, or idempotency-key support yet. The transfer path uses pessimistic row locks (stronger protection for this workflow) alongside `@Version`; do not claim a load-test result until you run and record one. Replace `ddl-auto: update` with managed Flyway/Liquibase migrations and move secrets to a secret manager before deployment.

## Build and test
```bash
mvn clean test
mvn package
```
