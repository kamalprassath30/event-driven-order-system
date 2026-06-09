🚀 Event Driven Order Management System (Microservices + Kafka)
📌 Overview

This project is a microservices-based event-driven system built using Spring Boot and Apache Kafka.

It simulates a real-world order processing workflow, where services communicate asynchronously using Kafka events.

Order Service → Creates orders and publishes events
Email Service → Consumes events and processes notifications
🏗️ Architecture
Order Service  ───▶ Kafka Topic ───▶ Email Service
Flow:
User creates an order via REST API
Order Service saves order and publishes event to Kafka
Kafka acts as a message broker
Email Service consumes the event
Email notification logic is triggered (simulated)
⚙️ Tech Stack
Java 17+
Spring Boot
Spring Web
Spring Data JPA
Apache Kafka
Maven
MySQL / H2 (based on configuration)
Docker (optional for Kafka setup)
📦 Microservices
🟢 Order Service

Responsible for:

Creating orders via REST APIs
Publishing order events to Kafka
Managing order data
🔵 Email Service

Responsible for:

Consuming Kafka order events
Processing notifications
Simulating email sending logic
🔁 Event Flow
Client → Order Service → Kafka → Email Service → Notification
📡 API Endpoints
Order Service
Create Order
POST /orders

Request Body:

{
  "product": "Laptop",
  "quantity": 1,
  "price": 75000
}

Response:

{
  "orderId": 101,
  "status": "CREATED"
}
📸 Screenshots

Add your screenshots in /screenshots folder

🔐 Future Enhancements

This project will be extended with:

JWT Authentication & Authorization 🔐
API Gateway (Spring Cloud Gateway) 🌐
Redis caching for performance optimization ⚡
Docker Compose for full system orchestration 🐳
Database per service architecture 🗄️
Circuit Breaker (Resilience4j) 🛡️

🚀 How to Run Locally
1. Start Kafka (if using Docker)
docker-compose up -d
2. Run Order Service
cd orders-service
mvn spring-boot:run
3. Run Email Service
cd email-service
mvn spring-boot:run
