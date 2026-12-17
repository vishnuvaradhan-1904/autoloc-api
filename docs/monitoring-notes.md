# Monitoring Notes — Prometheus & Grafana for AutoLoc

## Architecture
- Spring Boot Actuator exposes `/actuator/health` and `/actuator/prometheus`, while Micrometer formats JVM and HTTP metrics in Prometheus format.
- Prometheus (`autoloc-prometheus` on port `9090`) scrapes `host.docker.internal:8080/actuator/prometheus` every 5 seconds.
- Grafana (`autoloc-grafana` on port `3000`) connects to `http://prometheus:9090` and renders panels in the `AutoLoc Application Monitoring` dashboard.

## Selected Metrics
- `jvm_memory_used_bytes`: JVM memory currently used.
- `process_cpu_usage`: CPU utilization of the Spring Boot process.
- `sum(rate(http_server_requests_seconds_count[1m]))`: HTTP request rate per second.
- `histogram_quantile(0.95, sum by (le) (rate(http_server_requests_seconds_bucket[5m])))`: 95th percentile HTTP response time (when histogram buckets are enabled).
- `jvm_threads_live_threads`: Number of live JVM threads.

## Issue Resolved
- Explicitly permitted `/actuator/health` and `/actuator/prometheus` in `SecurityConfig` so Prometheus scraping and health checks are not blocked by authentication (`401`).
