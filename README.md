# Kafka-based Microservices Project (Order → Payment Flow)

This project demonstrates **event-driven microservices communication using Apache Kafka** and **Spring Boot**.

It simulates a simple **Order → Payment** workflow where services communicate asynchronously via Kafka topics.

---

## Tech Stack
- Java 17
- Spring Boot
- Apache Kafka
- Spring Kafka
- Docker & Docker Compose
- REST APIs

---

## Microservices Overview

### 1. Order Service
- Exposes a REST API to create an order
- Publishes `OrderCreatedEvent` to Kafka topic: `order-events`

### 2. Payment Service
- Listens to `order-events`
- Processes payment logic
- Publishes `PaymentCompletedEvent` to Kafka topic: `payment-events`

---

## Kafka Topics
| Topic Name        | Producer        | Consumer        |
|------------------|-----------------|-----------------|
| order-events     | Order Service   | Payment Service |
| payment-events   | Payment Service | (Future services like Inventory) |

---

## Event Flow

1. Client sends POST request to Order Service
2. Order Service publishes `OrderCreatedEvent`
3. Payment Service consumes the event
4. Payment status is calculated
5. `PaymentCompletedEvent` is published

## Sample Events

**OrderCreatedEvent**
```json
{
  "orderId": "uuid",
  "amount": 5000,
  "userId": "USER123"
}

** PaymentCompletedEvent**

{
  "orderId": "uuid",
  "paymentStatus": "SUCCESS"
}


## Running the Project

### 1. Start Kafka & Zookeeper
docker-compose up -d

### 2. Start Services
- Run Order Service
- Run Payment Service

### 3. Test using Postman
POST /orders

## Key Concepts Demonstrated
- Event-driven architecture
- Kafka Producer & Consumer
- Serialization & Deserialization
- Consumer Groups & Offset Management
- Asynchronous communication
- Microservices interaction

## Author
Anubhav Kaushik
