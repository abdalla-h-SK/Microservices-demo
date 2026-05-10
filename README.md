# Microservices Demo — Spring Boot

Spring Cloud microservices with Eureka, Config Server, Gateway, OpenFeign, and RestTemplate.

## Services

| Service          | Port | Role                              |
|------------------|------|-----------------------------------|
| config-server    | 8888 | Central config for all services   |
| eureka-server    | 8761 | Service registry & discovery      |
| gateway          | 8080 | Single entry point for clients    |
| product-service  | 8082 | Returns product strings           |
| order-service    | 8081 | Calls product-service (Feign + RT)|

## Startup Order (important!)

```
1. config-server   — must be first, others pull config from it
2. eureka-server   — must be up before services try to register
3. product-service
4. order-service
5. gateway
```

For each service:
```bash
cd <service-folder>
./mvnw spring-boot:run
```

## Test Endpoints

### Through Gateway (port 8080)

```bash
# Via OpenFeign
curl http://localhost:8080/api/orders/feign/42

# Via RestTemplate
curl http://localhost:8080/api/orders/rest-template/42

# Create an order
curl -X POST "http://localhost:8080/api/orders?productId=42"

# Get all products
curl -X Get "http://localhost:8080/api/orders"

# Get a product directly
curl http://localhost:8080/api/products/42
curl http://localhost:8080/api/products
```

### Directly (bypass gateway)

```bash
curl http://localhost:8081/api/orders/feign/42
curl http://localhost:8082/api/products/42
```

## Eureka Dashboard

Open http://localhost:8761 — you should see `GATEWAY`, `ORDER-SERVICE`, and `PRODUCT-SERVICE` registered.

## Config Server

Verify config is being served:
```bash
curl http://localhost:8888/order-service/default
curl http://localhost:8888/product-service/default
curl http://localhost:8888/gateway/default
```
