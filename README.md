# RemindAll - Real-Time Task Tracker

RemindAll is a personal project that implements a **real-time task tracking system** using **Spring Boot**, **Redis caching**, and **Kafka event streaming**. Tasks can be created, retrieved, and marked as complete, with real-time updates published via Kafka.

---

## 🛠 Tech Stack

- **Backend:** Java, Spring Boot
- **Database:** PostgreSQL
- **Cache:** Redis
- **Message Broker:** Kafka (with Zookeeper)
- **Docker:** For local development and orchestration
- **Build Tool:** Maven or Gradle
- **Logging:** SLF4J / Lombok

---

## ⚡ Features

- Create tasks with title and description.
- Retrieve tasks (with Redis caching for fast access).
- Complete tasks (status updated and published via Kafka).
- Real-time event streaming using Kafka (`task-events` topic).
- Dockerized environment for all dependencies (Postgres, Redis, Zookeeper, Kafka).

---

## 📦 Project Structure


---

## 🚀 Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/spiro-charles-wambua/RedisKafka.git
cd RemindAll
````

POSTGRES_USER=c2b_user
POSTGRES_PASSWORD=new_secure_password
POSTGRES_DB=safaricom_c2b
REDIS_HOST=localhost
REDIS_PORT=6479
KAFKA_BOOTSTRAP_SERVERS=localhost:9094


sudo docker compose up -d

```
# mvn spring-boot:run


### ⚖️ License

### MIT License © Charles Wambua