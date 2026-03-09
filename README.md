# Midas Core: Event-Driven Transaction Processing System

Midas Core is a high-performance backend system designed to handle financial transactions between traders using an event-driven architecture. Developed as part of the **J.P. Morgan Chase Advanced Software Engineering Forage Program**, this project demonstrates modern engineering practices for scalable and resilient distributed systems.

## 🚀 Key Features

- **Event-Driven Processing**: Leverages **Apache Kafka** to consume transaction updates asynchronously, ensuring decoupled and scalable message handling.
- **Automated Incentives**: Integrates with external REST services to apply transaction-based incentives automatically.
- **Data Persistence**: Uses **Spring Data JPA** with an H2 database for robust transactional logging and user balance management.
- **Relational Integrity**: Maintains strict consistency across user balances and transaction history.
- **Comprehensive Testing**: Includes integration tests with **Kafka Testcontainers** to ensure reliable performance in containerized environments.

## 🛠 Tech Stack

- **Languge**: Java 17
- **Framework**: Spring Boot 3.2.5
- **Messaging**: Apache Kafka (Spring Kafka)
- **Persistence**: Spring Data JPA / H2 Database
- **Build Tool**: Maven
- **Testing**: JUnit 5, Spring Boot Test, Testcontainers (Kafka)

## 🏗 Architecture

The system operates on an event-driven model:
1. **Producer**: External services push transaction data to the `trader-updates` Kafka topic.
2. **Consumer**: `KafkaConsumer` listens for these events, validates sender balances, and processes the transfer.
3. **Incentive Service**: For each valid transaction, the system queries a REST API to calculate and apply an incentive to the recipient.
4. **Persistence**: All balance updates and transaction logs are persisted to a relational database.

## 🏁 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- Docker (for Testcontainers during verification)

### Installation & Run

1. **Clone the repository**:
   ```bash
   git clone https://github.com/agmada-asa/MidasCore.git
   cd MidasCore
   ```

2. **Build the project**:
   ```bash
   ./mvnw clean install
   ```

3. **Run the application**:
   ```bash
   ./mvnw spring-boot:run
   ```

## 🧪 Testing

To run the automated tests, including the Kafka integration tests:
```bash
./mvnw test
```

## 📜 License

This project was completed as part of the J.P. Morgan Chase Forage experience. All rights to the original project structure and requirements belong to J.P. Morgan Chase & Co.
