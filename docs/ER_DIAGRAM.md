# Entity-Relationship (ER) Architecture

The database architecture is designed to maintain strict referential integrity and normalization. The schema maps entities using Hibernate/JPA to a MySQL backend.

*Note: GitHub natively renders the Mermaid syntax below into a visual diagram.*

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

## Schema Details and Constraints
1. **USERS Entity:** 
   - Primary table for authentication.
   - `password` field stores BCrypt-hashed credentials, not plain text.
2. **PROJECTS Entity:** 
   - Contains a Foreign Key (`user_id`) mapping to the `USERS` table.
   - Utilizes a One-To-Many relationship, indicating a single user serves as the owner of multiple distinct projects.
3. **TASKS Entity:** 
   - Contains a Foreign Key (`project_id`) mapping to the `PROJECTS` table.
   - Utilizes a One-To-Many relationship. Tasks are strictly bound to their parent project. Deletion of a parent project can be configured to cascade delete associated tasks.
