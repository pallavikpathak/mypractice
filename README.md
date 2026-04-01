# mypractice

A Spring Boot microservice deployed on AWS — built as a hands-on learning project covering Docker, ECR, ECS, RDS, and ALB.

---

## Tech Stack

- **Java 21**
- **Spring Boot 4.0.3**
- **PostgreSQL** (AWS RDS)
- **Docker** (multi-stage build, eclipse-temurin)
- **AWS** — EC2, ECR, ECS, RDS, ALB, Elastic IP

---

## AWS Architecture

```
Internet → ALB (port 80) → ECS Tasks (Spring Boot :8080) → RDS PostgreSQL
```

- **Region:** eu-north-1 (Stockholm)
- **ECS:** Fargate cluster with Application Load Balancer
- **RDS:** PostgreSQL on db.t4g.micro
- **Docker image:** hosted on Docker Hub (`pallavipk/mypractice`)

---

## Running Locally

### Prerequisites

- Java 21
- Maven
- Docker
- PostgreSQL running locally or via Docker

### Clone and run

```bash
git clone https://github.com/<your-username>/mypractice.git
cd mypractice
./mvnw spring-boot:run
```

### Run with Docker

```bash
docker build -t mypractice .
docker run -p 8080:8080 mypractice
```

### Health check

```bash
curl http://localhost:8080/actuator/health
```

---

## Docker Hub

```bash
docker pull pallavipk/mypractice
```

---

## Environment Variables

| Variable | Description |
|---|---|
| `SPRING_DATASOURCE_URL` | RDS JDBC URL |
| `SPRING_DATASOURCE_USERNAME` | DB username |
| `SPRING_DATASOURCE_PASSWORD` | DB password |

---
Java / Microservices / Cloud Developer  
15+ years enterprise Java, currently upskilling in AWS and AI integration.
