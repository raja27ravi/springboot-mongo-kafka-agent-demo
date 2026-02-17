# springboot-mongo-kafka-agent-demo

A learning project that combines:
- Spring Boot 3 + Java 21
- MongoDB (CRUD)
- Kafka (event-driven flow) using Redpanda (Kafka-compatible)
- Docker Compose for local run
- Kubernetes manifests for **Docker Desktop Kubernetes** (dev namespace)
- `agent_context/` bundle (OpenAPI + runbook + validation + log collector) for a local coding agent workflow

## Architecture (simple, realistic)
- `Order` CRUD API (`/api/orders`)
- On create/update/delete, the app publishes an `OrderEvent` to Kafka topic `orders.events`
- A Kafka consumer listens and writes an `OrderAudit` document to MongoDB (`order_audits`)

## Prereqs
- Java 21
- Docker Desktop
- (Optional) kubectl + Docker Desktop Kubernetes enabled
- (Optional) Ollama for local coding model

## 1) Run locally with Docker Compose
```bash
# from repo root
docker compose up --build
```

App: http://localhost:8080  
Swagger UI: http://localhost:8080/swagger-ui.html  
Health: http://localhost:8080/actuator/health

### Quick API test
```bash
curl -X POST http://localhost:8080/api/orders \
  -H "Content-Type: application/json" \
  -d '{"customerId":"C-100","items":[{"sku":"SKU-1","qty":2}]}'
```

## 2) Logs (local file)
The container writes logs to `/var/log/app/app.log` and it is mounted to `./logs/app.log`.

- Tail logs:
```bash
tail -n 200 logs/app.log
```

## 3) Kubernetes (Docker Desktop Kubernetes)
### Enable Kubernetes
Docker Desktop -> Settings -> Kubernetes -> **Enable Kubernetes** -> Apply & restart if asked.

### Build image locally and deploy
```bash
docker build -t spring-agent-demo:dev .
kubectl apply -f k8s/dev/namespace.yaml
kubectl apply -f k8s/dev/
kubectl -n dev rollout status deploy/spring-agent-demo
```

Port-forward:
```bash
kubectl -n dev port-forward svc/spring-agent-demo 8080:8080
```

Then open:
- http://localhost:8080/swagger-ui.html

### Validate (after port-forward)
Linux/WSL:
```bash
bash agent_context/validate/validate.sh
```

Windows PowerShell:
```powershell
powershell -ExecutionPolicy Bypass -File agent_context/validate/validate.ps1
```

## 4) Local coding model (Ollama) - pull Qwen2.5-Coder 14B
```bash
ollama pull qwen2.5-coder:14b
ollama run qwen2.5-coder:14b
```

## 5) Agent context pack
See `agent_context/`:
- `openapi.yaml` - API contract
- `runbook.md` - troubleshooting steps
- `logs/` - place logs here; use collector scripts to extract the latest error
- `validate/` - endpoint checks

## Notes
- For learning, this app publishes events directly after DB operations (no outbox). In production you’d often use an outbox or transactional messaging pattern.
