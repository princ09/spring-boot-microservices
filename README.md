# Spring Boot Microservices

Three Spring Boot 2.7 (Java 11) services:
- `discovery-server`: Eureka service registry (:8761)
- `inventory-service`: stock with atomic reserve (:8081)
- `order-service`: places orders, finds inventory by *name* through Eureka with a `@LoadBalanced` RestTemplate (:8082). If inventory is down, the order is saved as `PENDING_RETRY` instead of failing.

```bash
mvn test                  # unit tests (stock logic, order degradation paths)
docker compose up --build # then: curl -X POST 'localhost:8082/orders?sku=monitor&qty=1'
```
Dockerfiles per service, `docker-compose.yml`, and `k8s/deploy.yaml` (replicas, probes, resource limits) are included. CI runs `mvn verify` on GitHub Actions.

## Honest limits
- No live demo: Java services need a server and free hosts do not run three JVMs plus Eureka.
- Unit tests pass locally. The Docker, Compose and Kubernetes files were **not run** (no Docker or cluster in my build environment); treat them as reviewed templates.
- No API gateway, config server, auth, database (stock and orders are in memory), circuit breaker library or retry worker for `PENDING_RETRY`.
