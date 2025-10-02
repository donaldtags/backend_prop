# Prop_man
Property management system backend


# README.md (run instructions)


```md
# Property Backend - Spring Boot Skeleton


## Prerequisites
- Java 17
- Maven
- Docker & Docker Compose


## Run with Docker (Postgres + Redis)
1. Start dependencies:
```bash
docker-compose up -d
```
2. Edit `src/main/resources/application.yml` if you need to change DB/Redis host (defaults use localhost)
3. Build & run the app:
```bash
mvn clean package
java -jar target/property-backend-0.0.1-SNAPSHOT.jar
```
4. Open Swagger UI: http://localhost:8080/swagger-ui/index.html


## Notes
- Default JWT secret in application.yml must be changed to a secure random value before production.
- Use `pg_isready` to verify Postgres before starting the app.
```


---


# Performance notes and next steps (in-repo)


1. **Indexes**: run `CREATE INDEX` on frequently queried columns (email done). Add indexes for properties when added.
2. **Connection Pooling**: add Hikari config for production. Use pgbouncer or RDS proxy if hosting.
3. **Caching**: use Redis for property detail caches, search cache. Implement cache invalidation when updates occur.
4. **Search**: integrate Elasticsearch later for full-text and geo-sorting. Use ES for BM25 ranking + function_score.
5. **Pagination**: implement keyset/cursor pagination for property listing endpoints.


---


# That's it — project skeleton created


You can expand the repo with `Property` entities, `PropertyService`, `Image` handling with S3 signed URLs, and `Payment` service next. If you'd like, I can now:


- Add the `Property` module (entities, controllers, geo queries example + keyset pagination).
- Add payment skeleton (Stripe + Ecocash adapter interfaces).
- Provide sample Postman collection and Swagger/OpenAPI spec.


Tell me which one to add next and I will append it into this project skeleton.
