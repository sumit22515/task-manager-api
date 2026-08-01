# 🗄️ Entity-Relationship (ER) Diagram

Below is the database schema for the Task Management API. 

*GitHub automatically renders this diagram using Mermaid.*

```mermaid
erDiagram
    USERS {
        Long id PK
        String username
        String email
        String password
    }
    
    PROJECTS {
        Long id PK
        String name
        String description
        Long user_id FK
    }
    
    TASKS {
        Long id PK
        String title
        String status
        Long project_id FK
    }

    USERS ||--o{ PROJECTS : "creates"
    PROJECTS ||--o{ TASKS : "contains"
```

## Relationships Explained
* **One-to-Many (Users ➔ Projects):** A single user can create and manage multiple projects.
* **One-to-Many (Projects ➔ Tasks):** A single project can contain multiple tasks.
