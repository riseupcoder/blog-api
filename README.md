# blog-api

```mermaid
classDiagram
    class User {
        UUID id
        String username
        String email
        String password
    }
    class Post {
        UUID id
        String title
        String content
    }
    class Comment {
        UUID id
        String content
    }
    class Category {
        UUID id
        String name
    }
    class Tag {
        UUID id
        String name
    }
    User "1" --> "*" Post : writes
    User "1" --> "*" Comment : writes
    Post "1" *-- "*" Comment : contains
    Post "*" -- "*" Tag : tagged_with
    Category "1" --> "*" Post : categorizes
```   
