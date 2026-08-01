# 📚 API Documentation

Base URL: `http://localhost:8081/api`

### 🔒 Authentication Endpoints
| Method | Endpoint | Description | Auth Required |
|--------|----------|-------------|---------------|
| `POST` | `/auth/register` | Register a new user | No |
| `POST` | `/auth/login` | Login and receive a JWT token | No |

### 📁 Project Endpoints
*Note: All endpoints below require a valid JWT token in the `Authorization: Bearer <token>` header.*

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/projects` | Create a new project |
| `GET` | `/projects` | Get all projects for the authenticated user |
| `GET` | `/projects/{id}` | Get a specific project |

### ✅ Task Endpoints
| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/tasks` | Create a new task within a project |
| `GET` | `/tasks/project/{projectId}` | Get all tasks for a specific project |
| `PUT` | `/tasks/{taskId}` | Update a task's status or details |
| `DELETE` | `/tasks/{taskId}` | Delete a task |

## Authentication Example
To access secured endpoints, pass the JWT token received from `/auth/login` in the Header:
```http
Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```
