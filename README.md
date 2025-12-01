# Spring Boot 4.0 Demo Project

Bu proje Spring Boot 4.0'daki yeni özellikleri gösterir.

## İçerik

### 1. HTTP Service Clients
- `ExternalApiClient` interface'i otomatik olarak implement edilir
- Declarative HTTP çağrıları

### 2. API Versioning
- `UserController` içinde `@ApiVersion` annotation'ı ile versiyonlama
- Query parameter: `?version=1` veya `?version=2`
- Header: `X-API-Version: 2`

### 3. RestTestClient
- `UserApiTest` içinde yeni RestTestClient kullanımı
- Integration test için ideal

### 4. Virtual Threading
- `application.properties` içinde aktif edildi
- JDK HttpClient otomatik kullanır

### 5. OpenTelemetry
- `spring-boot-starter-opentelemetry` dependency eklendi
- Tracing endpoint: `http://localhost:4318/v1/traces`

### 6. In-Memory H2 Database
- JPA ile User entity
- H2 Console: http://localhost:8080/h2-console
- JDBC URL: `jdbc:h2:mem:testdb`

## Çalıştırma

### 1. Docker servislerini başlat
```bash
docker-compose up -d
```

Bu komut şu servisleri başlatır:
- **MongoDB** (port 27017) - username: admin, password: admin123
- **Redis** (port 6379) - password: redis123
- **Zipkin** (port 9411) - Distributed tracing UI

### 2. Spring Boot uygulamasını başlat
```bash
./mvnw spring-boot:run
```

### 3. Servisleri durdur
```bash
docker-compose down
```

### Servis URL'leri
- Spring Boot App: http://localhost:8080
- Zipkin UI: http://localhost:9411
- H2 Console: http://localhost:8080/h2-console

## Test

```bash
./mvnw test
```

## API Örnekleri

### User oluştur
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"Ali","email":"ali@example.com"}'
```

### API V1 - Full user data
```bash
curl "http://localhost:8080/api/users?version=1"
```

### API V2 - Simplified data (header ile)
```bash
curl -H "X-API-Version: 2" http://localhost:8080/api/users
```

### Health Check
```bash
curl http://localhost:8080/actuator/health
```

## Gereksinimler

- Java 21+
- Maven 3.8+
- Spring Boot 4.0

## Spring Boot 4.0 Features

✅ HTTP Service Clients
✅ API Versioning
✅ RestTestClient (Spring Framework 7.0.1+ gerektirir)
✅ Virtual Threading
✅ OpenTelemetry
✅ Jakarta EE 9+
✅ MongoDB Integration
✅ Redis Integration
✅ Zipkin Distributed Tracing

## Docker Services

Proje MongoDB, Redis ve Zipkin kullanır. `docker-compose.yml` dosyası bu servisleri başlatır:

```yaml
- MongoDB 8.0 (port 27017)
- Redis 7 Alpine (port 6379)
- Zipkin Latest (port 9411)
```
