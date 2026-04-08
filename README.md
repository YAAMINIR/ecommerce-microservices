# Microservices E-Commerce Backend

Full microservices architecture: Users, Products, Orders, Payments — REST + Kafka.

## Services
| Service | Port | Description |
|---------|------|-------------|
| api-gateway | 8080 | Spring Cloud Gateway |
| user-service | 8081 | Auth + profile |
| product-service | 8082 | Inventory + catalog |
| order-service | 8083 | Order lifecycle |
| payment-service | 8084 | Payment processing |

## Patterns
- Saga pattern for distributed transactions
- Spring Cloud Eureka for service discovery
- Kafka for async inter-service events
- Centralized config with Spring Cloud Config

## Run
```bash
docker-compose up -d
```
