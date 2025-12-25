This is a Java Hibernate project that demonstrates how to implement a Many-to-Many relationship between two entities using Hibernate ORM with JPA annotations. 
A many-to-many relationship occurs when multiple records in one table are associated with multiple records in another table, typically using a join table that maps between them.
🧱 Features
✔️ Demonstrates Many-to-Many mapping using Hibernate with annotations
✔️ Includes entity classes with relational mapping
✔️ Shows how a join table is used by Hibernate behind the scenes
✔️ Maven-based Java project

🛠️ How It Works

In a Many-to-Many mapping:

Two entity classes are related to each other such that each instance of one entity can relate to multiple instances of the other.

Hibernate manages the association through an intermediate join table in the database.

The mapping is usually specified via @ManyToMany and @JoinTable annotations.


📄 License
This project is open source — feel free to fork, modify, and expand on it!
