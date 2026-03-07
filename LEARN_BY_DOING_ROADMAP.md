# Digital Wallet: 12-Week Learn-by-Doing Roadmap

This plan is designed for your pace: ~4 hours/day.
Goal: become Spring Boot junior-ready by building production-style features in this exact project.

## How to Use This Plan
- Work in weekly branches: `week-01`, `week-02`, etc.
- For each week:
  - Implement features.
  - Write tests.
  - Open a PR (even if solo) and do a self-review.
- Do not move to the next week until tests pass.

## Week 1: Cleanup + Baseline Quality
Focus:
- Fix dependency and naming issues.
- Standardize responses and validation behavior.

Tasks:
- Clean `pom.xml`:
  - Remove duplicate dependencies.
  - Replace custom test starters with `spring-boot-starter-test`.
- Fix naming typos and consistency:
  - `createDafaultWallet` -> `createDefaultWallet`
  - `ValidtionExceptionHandler` -> `ValidationExceptionHandler`
- Add proper HTTP statuses:
  - `POST /users` should return `201 Created`.

Files:
- `pom.xml`
- `src/main/java/com/example/demo/service/UserService.java`
- `src/main/java/com/example/demo/service/WalletService.java`
- `src/main/java/com/example/demo/controller/UserController.java`
- `src/main/java/com/example/demo/exception/ValidtionExceptionHandler.java`

Definition of Done:
- `./mvnw test` passes.
- API behavior is consistent for success and validation errors.

## Week 2: Real Error Handling
Focus:
- Remove generic runtime errors and return meaningful API errors.

Tasks:
- Create custom exceptions:
  - `UserNotFoundException`
  - `DuplicateUserException`
- Add global exception handler with structured JSON response:
  - timestamp, status, message, path.
- Return `404` for missing user, `409` for duplicate user.

Files:
- `src/main/java/com/example/demo/service/WalletService.java`
- `src/main/java/com/example/demo/service/UserService.java`
- `src/main/java/com/example/demo/exception/*`

Definition of Done:
- Missing user no longer returns `500`.
- Errors are standardized.

## Week 3: DB Constraints + Migrations
Focus:
- Make data rules enforced by database, not only Java code.

Tasks:
- Add unique constraints for `users.email` and possibly `users.username`.
- Add `nullable = false` where required.
- Add Flyway and create migration scripts.
- Stop relying only on `ddl-auto=update`.

Files:
- `src/main/java/com/example/demo/model/User.java`
- `src/main/java/com/example/demo/model/Wallet.java`
- `src/main/resources/application.properties`
- `src/main/resources/db/migration/*`

Definition of Done:
- App starts with migrations.
- Duplicate email fails with clear response.

## Week 4: Wallet Creation API + Validation
Focus:
- Complete wallet API (currently only list endpoint exists).

Tasks:
- Add `POST /wallets`.
- Use `@Valid` in controller.
- Fix balance rule (`>= 0` if intended).
- Prevent invalid enum/null cases cleanly.

Files:
- `src/main/java/com/example/demo/controller/WalletController.java`
- `src/main/java/com/example/demo/dto/WalletDTO.java`
- `src/main/java/com/example/demo/service/WalletService.java`

Definition of Done:
- You can create wallets via API.
- Validation errors are clean and predictable.

## Week 5: Transaction APIs (Core Domain)
Focus:
- Implement money operations as domain actions.

Tasks:
- Add endpoints:
  - `POST /wallets/{id}/deposit`
  - `POST /wallets/{id}/withdraw`
  - `POST /wallets/transfer`
- Add business rules:
  - no negative amounts
  - no overdraft
  - same-currency transfer only (for now)
- Wrap operations in transactions.

New files suggested:
- `TransactionService`
- request DTOs (`DepositRequest`, `WithdrawRequest`, `TransferRequest`)

Definition of Done:
- Deposit/withdraw/transfer work safely and atomically.

## Week 6: Concurrency + Consistency
Focus:
- Prevent race conditions (critical in wallet systems).

Tasks:
- Add optimistic locking (`@Version`) on `Wallet`.
- Handle concurrent update failures gracefully.
- Add tests simulating concurrent transfers.

Files:
- `src/main/java/com/example/demo/model/Wallet.java`
- `src/main/java/com/example/demo/service/*`
- `src/test/java/com/example/demo/*`

Definition of Done:
- Concurrent operations do not corrupt balances.

## Week 7: Security Fundamentals
Focus:
- Introduce authentication and authorization.

Tasks:
- Add Spring Security.
- Add JWT auth flow.
- Roles:
  - `USER` can access own wallets.
  - `ADMIN` can list all users/wallets.
- Restrict endpoints by role and ownership.

Definition of Done:
- Protected endpoints require token.
- Unauthorized access is blocked correctly.

## Week 8: Testing Upgrade
Focus:
- Move from minimal tests to serious test coverage.

Tasks:
- Unit tests for services with Mockito.
- Integration tests for controllers with `MockMvc`.
- Add Testcontainers for PostgreSQL integration tests.

Definition of Done:
- Meaningful tests for major flows.
- CI-ready test suite.

## Week 9: Auditing + Observability
Focus:
- Make actions traceable.

Tasks:
- Add audit table/entity for balance-changing operations.
- Structured logging with request correlation ID.
- Add Actuator health endpoint.

Definition of Done:
- Every transfer/deposit/withdraw has an audit record.

## Week 10: Docker + Environment Hardening
Focus:
- Production-like local deployment.

Tasks:
- Move secrets to env vars.
- Improve Dockerfile and compose healthchecks.
- Add profiles: `local`, `test`, `prod`.

Files:
- `Dockerfile`
- `docker-compose.yaml`
- `src/main/resources/application.properties`
- `src/main/resources/application-*.properties`

Definition of Done:
- `docker compose up` boots healthy app + db.

## Week 11: API Documentation + Client Quality
Focus:
- Make API consumable by frontend/other services.

Tasks:
- Add OpenAPI/Swagger docs.
- Add consistent pagination on list endpoints.
- Add request/response examples.

Definition of Done:
- API contract is discoverable and clear.

## Week 12: Capstone Hardening Sprint
Focus:
- Polish and present as portfolio-grade project.

Tasks:
- Refactor repetitive mapping logic (MapStruct/manual mapper class).
- Improve README with architecture diagram and run instructions.
- Add sample Postman/Bruno collection.
- Final bug-fix + cleanup sprint.

Definition of Done:
- Recruiter can run project in minutes.
- Project demonstrates enterprise-style backend practices.

---

## Daily 4-Hour Template
- 60 min: learn one focused concept.
- 120 min: implement feature in this project.
- 45 min: write tests.
- 30 min: refactor and clean code.
- 15 min: commit + notes (what learned / what broke / what fixed).

## Recommended Books by Phase
- Weeks 1-4: **Spring Start Here**
- Weeks 5-8: **Spring in Action**
- Weeks 5-12: **Effective Java** (selected items)
- Weeks 6-12: **Designing Data-Intensive Applications** (transactions/consistency chapters)

## Progress Milestones
- End of Week 4: clean CRUD + validation + proper errors.
- End of Week 8: secure app with solid tests.
- End of Week 12: portfolio-level Spring Boot wallet backend.
