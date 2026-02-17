# Runbook (dev learning)

## Common checks
1. Is Mongo up?
   - Docker: `docker ps | grep mongo`
   - K8s: `kubectl -n dev get pods`

2. Is Kafka (Redpanda) up?
   - Docker: `docker ps | grep redpanda`
   - K8s: `kubectl -n dev get pods`

3. App health:
   - `GET /actuator/health`

## If the app fails to start
- Check logs:
  - Docker Compose: `tail -n 200 logs/app.log`
  - K8s: `kubectl -n dev logs deploy/spring-agent-demo --tail=200`

## Kafka connection issues
- Ensure `KAFKA_BOOTSTRAP` points to:
  - Docker: `redpanda:9092`
  - K8s: `redpanda.dev.svc.cluster.local:9092`

## Mongo connection issues
- Ensure `MONGO_URI` points to:
  - Docker: `mongodb://mongo:27017/agentdemo`
  - K8s: `mongodb://mongo.dev.svc.cluster.local:27017/agentdemo`
