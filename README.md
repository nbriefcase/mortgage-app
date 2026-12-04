# Mortgage Assessment Microservice

A Java REST microservice that evaluates mortgage feasibility and calculates monthly mortgage based on configurable
interest rates.

### Basic Technology Stack

- Java 21
- Spring Boot 3.5.16
- Maven
- Springdoc OpenAPI
- JUnit 5, Mockito and MockMvc

### Business Rules

A mortgage is feasible when both conditions are satisfied:

- Loan value must not exceed four times annual income.
- Loan value must not exceed the property value.

loanValue <= income * 4
loanValue <= homeValue

Monthly repayments are calculated using the standard fixed-rate amortization formula.

### Interest Rate Configuration

Interest rates are externalized through Spring Boot @ConfigurationProperties.

Example application.yml:

```yaml
mortgage:
  interest-rates:
    - maturity-period: 10
      interest-rate: 3.25
    - maturity-period: 15
      interest-rate: 3.50
    - maturity-period: 20
      interest-rate: 3.75
    - maturity-period: 25
      interest-rate: 4.00
    - maturity-period: 30
      interest-rate: 4.25
```

### Notes:

- Rates are loaded into an in-memory repository during application startup.
- Each rate contains: maturityPeriod, interestRate, lastUpdate <br>
- Configuration can be overridden modifying the application.yml or using environment variables. <br>
- Changes require an application restart.

### REST API

- GET /api/interest-rates ==> Returns all configured mortgage interest rates.

Example response:

```json
[
  {
    "maturityPeriod": 20,
    "interestRate": 3.75,
    "lastUpdate": "2026-12-04T12:00:00Z"
  }
]
```

- POST /api/mortgage-check ==> Evaluates mortgage feasibility and calculates monthly repayments.

Example request:

```json
{
  "income": 50000,
  "maturityPeriod": 20,
  "loanValue": 150000,
  "homeValue": 200000
}
```

Example response:

```json
{
  "feasible": true,
  "monthlyCosts": 889.33
}
```

### HTTP status codes

- Status Description
- 200 Successful request
- 400 Invalid request
- 404 Interest rate not found
- 500 Unexpected error

## Build and Execution

Requirements: JDK 21 and Maven 3.9+.

Build:

```bash
mvn clean package
```

Run tests:

```bash
mvn clean verify
```

Start application:

```bash
mvn spring-boot:run
```

Or:

```bash
java -jar target/mortgage-service-0.0.1-SNAPSHOT.jar
```

Application URL: http://localhost:8080

### API documentation and monitoring
- Swagger UI: http://localhost:8080/swagger-ui.html
- OpenAPI: http://localhost:8080/v3/api-docs
- Health: http://localhost:8080/actuator/health

### Testing

The project includes basic unit and integration tests using JUnit 5, Mockito and MockMvc.

Execute all tests:

```bash
mvn clean verify
```

### Improvements to Production

- Configuration management: Centralized interest rate management with Spring Cloud Config or Kubernetes ConfigMaps.
- Persistence: PostgreSQL if historical rates and auditability are required.
- Security: Spring Security with OAuth2/JWT authentication and authorization.
- Observability: Structured logging, Prometheus, Grafana.
- Deployment: Implement CI/CD pipelines with GitHub Actions.
- Auditing: Track interest rate changes.

### Next Step: GitHub Actions

The next step is implementing a GitHub Actions CI/CD pipeline.

Proposed pipeline PART 1:

```text
Push / Pull Request
Setup Java 21
Maven Build
Unit + Integration Tests
Package JAR
```

PART 2: it would be docker/kubernetes flows