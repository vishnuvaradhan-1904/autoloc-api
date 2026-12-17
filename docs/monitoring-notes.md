# Monitoring Notes — Prometheus & Grafana (`autoloc-api`)

## Architecture
* **Spring Boot Actuator & Micrometer:** Exposes `/actuator/health` and `/actuator/prometheus` on `http://localhost:8080`.
* **Prometheus (`autoloc-prometheus`):** Runs via Docker Compose (`monitoring/prometheus.yml`) on `http://localhost:9090`, scraping `http://host.docker.internal:8080/actuator/prometheus` every 5 seconds.
* **Grafana (`autoloc-grafana`):** Runs via Docker Compose on `http://localhost:3000`, connected to Prometheus (`http://prometheus:9090`) with the **AutoLoc Application Monitoring** dashboard.

## Key Metrics & Queries
* **JVM Memory Used:** `jvm_memory_used_bytes`
* **Process CPU Usage:** `process_cpu_usage`
* **HTTP Request Rate:** `sum(rate(http_server_requests_seconds_count[1m]))`
* **Live Threads:** `jvm_threads_live_threads` (observed steady around 24–25 threads during testing, showing healthy thread stability with no leak)
