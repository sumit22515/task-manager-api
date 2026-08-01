# API Documentation

Base URL Configuration: `http://localhost:8081/api`

## Authentication and Authorization
The API utilizes stateless JWT (JSON Web Token) authentication. Secured endpoints require the inclusion of an `Authorization` header containing a valid Bearer token.

**Header Format:**
```http
Authorization: Bearer <your_jwt_token_here>
```

### Authentication Endpoints
| HTTP Method | Endpoint | Description | Authentication Required |
|-------------|----------|-------------|-------------------------|
| `POST` | `/auth/register` | Registers a new user and hashes credentials. | No |
| `POST` | `/auth/login` | Authenticates credentials and issues a JWT token. | No |

## Resource Endpoints

### Project Management
All project-related endpoints require Bearer token authentication.

| HTTP Method | Endpoint | Description |
|-------------|----------|-------------|
| `POST` | `/projects` | Creates a new project associated with the authenticated user. |
| `GET` | `/projects` | Retrieves a list of all projects owned by the authenticated user. |
| `GET` | `/projects/{id}` | Retrieves detailed information for a specific project by its ID. |

### Task Management
All task-related endpoints require Bearer token authentication.

| HTTP Method | Endpoint | Description |
|-------------|----------|-------------|
| `POST` | `/tasks` | Creates a new task and associates it with a specific project ID. |
| `GET` | `/tasks/project/{projectId}` | Retrieves all tasks associated with a specified project. |
| `PUT` | `/tasks/{taskId}` | Modifies an existing task's details or completion status. |
| `DELETE` | `/tasks/{taskId}` | Permanently removes a task from the database. |
