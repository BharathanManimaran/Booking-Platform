# Global Class Offering Booking System Backend

A robust, concurrent, timezone-aware scheduling platform backend engineering architecture designed for international teachers and students.

## ⚙️ Tech Stack & Dependencies
* **Framework Core**: Spring Boot 3.2.5 (Java 17 execution context)
* **Database Platform**: MySQL 8.x
* **Database Migrations Engine**: Flyway Migrator DB
* **Performance Testing Engines**: Threaded Virtual Barrier Latches (JUnit 5)

## 🏗️ Technical Architectural Choices

### 1. Bulletproof Concurrency Handling
* High volume class updates and burst checkout checkouts are synchronized cleanly at the storage tier using a row-level **Pessimistic Write Lock (`SELECT ... FOR UPDATE`)**.
* This choice serializes conflicting parent ticket allocations, eliminating distributed inventory state corruption and preventing race conditions or seat overselling.

### 2. Global Timezone Processing Strategy
* All input dates submitted by creators globally are intercepted, split down to local ISO-8601 offset timelines, normalized into absolute **UTC timestamp markers**, and committed directly to the database.
* The system applies zone transformations at the dynamic presentation layer using target parameters (`?timezoneId=America/New_York`) inside responsive DTO matrices, removing data loop recursion.

### 3. Infinite Recursion Loop Protection
* Bidirectional entity relationships are cleanly cut out by using custom presentation DTO mappings combined with Jackson JSON properties (`@JsonIgnoreProperties`). This stops serialization loops entirely.

---

## 🚀 Step-by-Step Instructions to Run Locally

### Approach A: Manual Boot (Native Environment)
1. Initialize a clean MySQL catalog database: `CREATE DATABASE booking_db;`
2. Update login variables inside your local `application.properties` configuration file.
3. Run the application from your root directory:
```bash
./mvnw spring-boot:run
```

### Approach B: Multi-Container Setup (Docker Desktop)
```bash
docker compose up --build
```

---

## 🧪 Performance Concurrency Verification Run
Execute the multi-threaded booking load tests directly using the Maven tool chain:
```bash
./mvnw test -Dtest=BookingServiceConcurrencyTest
```
