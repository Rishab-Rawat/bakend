# TaskFlow Backend project

A REST API for team-based task tracking, built with Java 21, Spring Boot, Spring Security, JWT, Spring Data JPA and MySQL.

## Implemented features

- User registration, login, profile read/update and stateless logout response.
- BCrypt password hashing and JWT bearer authentication.
- Create teams, list members, and add already-registered users to a team (owner only).
- Create, read, update and delete tasks; assign tasks to users; update task status.
- Search by title/description (`q`), filter by status/team/assigned-to-me, and sort by creation date, due date, title or update date.
- Task comments and file attachments (10 MB maximum per file).
- Centralized validation/error responses and Swagger UI.
- Access checks for task and team membership.

## Requirements

- JDK 21+
- Maven 3.9+
- MySQL 8+

## Run locally

1. Create a MySQL database (or let MySQL create it using the URL below):
   ```sql
   CREATE DATABASE taskflow;
   ```
2. Copy `.env.example` as a reference and configure environment variables (defaults are for local development only):
   ```bash
   # macOS/Linux
   export DB_URL='jdbc:mysql://localhost:3306/taskflow?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
   export DB_USERNAME='root'
   export DB_PASSWORD='your-password'
   export JWT_SECRET='replace-with-a-random-secret-at-least-32-bytes-long'
   ```
   On Windows PowerShell use `$env:DB_PASSWORD="your-password"` etc.
3. Start the API:
   ```bash
   mvn spring-boot:run
   ```
4. Open Swagger at `http://localhost:8080/swagger-ui.html`.

For a packaged build:
```bash
mvn clean package
java -jar target/taskflow-backend-1.0.0.jar
```

## API overview

All endpoints except registration, login and OpenAPI documentation require `Authorization: Bearer <JWT>`.

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/auth/register` | Register account |
| POST | `/api/auth/login` | Login and receive JWT |
| GET | `/api/auth/me` | Current profile |
| PUT | `/api/auth/me` | Update display name |
| POST | `/api/auth/logout` | Client logout acknowledgement |
| POST | `/api/teams` | Create team (creator is owner/member) |
| GET | `/api/teams/{id}/members` | List team members |
| POST | `/api/teams/{id}/invitations` | Add registered user by email (owner only) |
| POST | `/api/tasks` | Create task |
| GET | `/api/tasks` | List/search/filter/sort tasks |
| GET | `/api/tasks/{id}` | Task details |
| PUT | `/api/tasks/{id}` | Update task (creator only) |
| PATCH | `/api/tasks/{id}/status` | Change task status (creator/assignee) |
| DELETE | `/api/tasks/{id}` | Delete task (creator only) |
| GET/POST | `/api/tasks/{id}/comments` | List/add comments |
| GET/POST | `/api/tasks/{id}/attachments` | List/upload attachments |
| GET | `/api/tasks/{id}/attachments/{attachmentId}` | Download attachment |

### Task query parameters

`GET /api/tasks?status=OPEN&q=design&teamId=1&assignedToMe=true&sort=dueDate`

- `status`: `OPEN`, `IN_PROGRESS`, `COMPLETED`
- `q`: case-insensitive search in title and description
- `teamId`: team filter
- `assignedToMe`: true/false
- `sort`: `createdAt` (default), `updatedAt`, `dueDate`, `title`

### Example requests

Register:
```http
POST /api/auth/register
Content-Type: application/json

{"name":"Alex Morgan","email":"alex@example.com","password":"strongPass123"}
```

Create a task:
```http
POST /api/tasks
Authorization: Bearer <JWT>
Content-Type: application/json

{"title":"Prepare sprint plan","description":"Collect team estimates","dueDate":"2026-12-20","assigneeId":2,"teamId":1}
```

Update status:
```http
PATCH /api/tasks/1/status
Authorization: Bearer <JWT>
Content-Type: application/json

{"status":"COMPLETED"}
```

Upload attachment using multipart form data with key `file`.

## Data model

`AppUser` owns/creates `Team` and `Task` records. `TeamMember` links users to teams. Tasks can optionally belong to a team and have an assignee. `TaskComment` and `TaskAttachment` are linked to tasks and their author/uploader.

## Security and production notes

- Never use the development JWT secret or default database password in production. Supply secrets through a secret manager/environment.
- Configure HTTPS, CORS allowlists, database migrations (Flyway/Liquibase), rate limiting, audit logging and backup/retention policies before production use.
- Uploads are stored on local disk. For multi-instance production deployments, use private object storage, malware scanning, content-type validation and download authorization.
- Logout is stateless: the client must discard its JWT. Immediate server-side token revocation/refresh-token rotation is not implemented.
- Team invitations currently add an already-registered user directly; email delivery, invitation tokens and accept/decline workflow are not implemented.
- Optional WebSocket/SSE notifications and generative-AI task assistance are not implemented.

## Tests

Run `mvn test`. Add integration tests against a disposable MySQL/Testcontainers instance before deployment; the included test suite is a starter smoke test, not a full security or concurrency certification.

## GitHub submission

1. Create a **public** empty repository named `taskflow-backend` on GitHub.
2. From this project folder run:
   ```bash
   git init
   git add .
   git commit -m "Build TaskFlow task management backend"
   git branch -M main
   git remote add origin https://github.com/<your-username>/taskflow-backend.git
   git push -u origin main
   ```
3. Submit `https://github.com/<your-username>/taskflow-backend`.

Do not commit `.env`, credentials, uploaded files or production secrets.
