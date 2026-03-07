# digitalwallet

## Dev
Start Postgres in Docker, run Spring Boot locally with the `dev` profile.

```bash
docker compose --profile dev up -d db
SPRING_PROFILES_ACTIVE=dev ./mvnw spring-boot:run
```

Auto-compile and restart on file changes:

```bash
./dev.sh
```

## Prod
Run the full app in Docker with the `prod` profile.

```bash
docker compose --profile prod up --build
```
