# 🧠 Analytics Manager

**Analytics Manager** is a Spring Boot–based backend system designed for collecting, storing, and visualizing real-time analytics data.  
It integrates **Kafka**, **MySQL**, **Prometheus**, and **Grafana** to enable seamless event ingestion, persistence, and performance monitoring.

---

## ⚙️ Tech Stack

- **Spring Boot (Java 17+)**
- **Apache Kafka** — message streaming
- **MySQL** — data persistence
- **Prometheus** — metrics scraping
- **Grafana** — visualization dashboard
- **Docker / VirtualBox (optional)** — local service management

---

## 🏗️ Architecture Overview

```
┌────────────┐     ┌────────────┐     ┌────────────┐
│ Producer   │ --> │  Kafka     │ --> │  Consumer  │
└────────────┘     └────────────┘     └────────────┘
                                           │
                                           ▼
                                    ┌──────────────┐
                                    │ MySQL DB     │
                                    └──────────────┘
                                           │
                                           ▼
                                    ┌──────────────┐
                                    │ Prometheus   │
                                    └──────────────┘
                                           │
                                           ▼
                                    ┌──────────────┐
                                    │ Grafana      │
                                    └──────────────┘
```

---

## 🚀 Setup Instructions

### 1️⃣ Start Required Services on Ubuntu

```bash
sudo systemctl start kafka
sudo systemctl start mysql
sudo systemctl start prometheus
sudo systemctl start grafana-server
```

Verify Prometheus:
```bash
sudo systemctl status prometheus
```

---

### 2️⃣ Configure MySQL

Login and create database:
```bash
mysql -u root -p
CREATE DATABASE analytics_manager;
CREATE USER 'amuser'@'%' IDENTIFIED BY 'Am@12345';
GRANT ALL PRIVILEGES ON analytics_manager.* TO 'amuser'@'%';
FLUSH PRIVILEGES;
```

---

### 3️⃣ Configure Prometheus (`/etc/prometheus/prometheus.yml`)

```yaml
- job_name: "spring-boot-app"
  metrics_path: "/actuator/prometheus"
  static_configs:
    - targets: ["xxx.xxx.xxx.xxx:8080"]   # Replace with your Ubuntu IP
      labels:
        app: "spring-boot"
```

Restart Prometheus:
```bash
sudo systemctl restart prometheus
```

---

## 🧩 Spring Boot Configuration

Your `application.properties` should look like this:

```properties
# ===============================
#  Kafka Configuration
# ===============================
spring.kafka.bootstrap-servers=xxx.xxx.xxx.xxx:9092
spring.kafka.consumer.group-id=metrics-consumer-group
spring.kafka.producer.key-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.producer.value-serializer=org.apache.kafka.common.serialization.StringSerializer
spring.kafka.consumer.key-deserializer=org.apache.kafka.common.serialization.StringDeserializer
spring.kafka.consumer.value-deserializer=org.apache.kafka.common.serialization.StringDeserializer

# ===============================
#  MySQL Database Configuration
# ===============================
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.datasource.url=jdbc:mysql://xxx.xxx.xxx.xxx:3306/analytics_manager?allowPublicKeyRetrieval=true&useSSL=false
spring.datasource.username=amuser
spring.datasource.password=Am@12345

# ===============================
#  JPA / Hibernate Settings
# ===============================
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

# ===============================
#  Prometheus / Actuator Configuration
# ===============================
management.endpoints.web.exposure.include=*
management.endpoint.prometheus.enabled=true
management.metrics.export.prometheus.enabled=true
management.server.port=8080

server.address=0.0.0.0
management.endpoints.web.base-path=/actuator
server.port=8080
```

---

## 🧪 Testing

Use **Postman** to produce an event:
```
POST http://localhost:8080/producer/event
Body: raw (text/plain)
Hello from Postman!
```

Response:
```
✅ Sent to Kafka: Hello from Postman!
```

Check MySQL:
```sql
SELECT * FROM analytics_events;
```

---

## 📊 Grafana Visualization

1. Access Grafana in your browser:  
   👉 `http://xxx.xxx.xxx.xxx:3000`
2. Add Prometheus as a data source (`http://localhost:9090`)
3. Import Dashboard ID **11378** (Spring Boot Statistics)
4. Observe metrics like:
   - Request rate and latency  
   - JVM memory usage  
   - Kafka and DB connection metrics

---

## 📂 Project Structure

```
analytics-manager/
├── src/main/java/org/example/
│   ├── config/
│   │   └── KafkaTopicConfig.java
│   ├── controller/
│   │   └── ProducerController.java
│   ├── entity/
│   │   └── MessageEntity.java
│   └── repository/
│       └── MessageRepository.java
├── resources/
│   ├── application.properties
│   └── logback.xml
└── build.gradle
```

---

## 🔍 Common Troubleshooting

| Issue | Possible Fix |
|-------|---------------|
| `Connection refused on MySQL` | Ensure MySQL binds to `0.0.0.0` in `/etc/mysql/mysql.conf.d/mysqld.cnf` |
| `Kafka not reachable` | Check if Kafka listener is set to external IP |
| `Prometheus target down` | Verify Spring Boot app is running and accessible at `/actuator/prometheus` |
| `Grafana dashboard empty` | Ensure Prometheus target shows `UP` and data source is correct |
