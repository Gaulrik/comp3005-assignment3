# COMP3005 Assignment 3: Student Database CRUD App

## Overview
Java application that connects to a PostgreSQL database and performs Create, Read, Update, Delete.

## Prerequisites
- Java 17+ 
- Maven
- PostgreSQL installed locally

## Database Setup
1. Create a database named `studentdb` in pgAdmin.
2. Run `db/01_schema.sql` to create the `students` table.
3. Run `db/02_seed.sql` to add the initial records:
   - John Doe
   - Jane Smith
   - Jim Beam

## 💻 Running the App
### Requirements
- PostgreSQL installed locally (port 5432)
- Java JDK version 17+
- Maven installed (or use IntelliJ to run Maven)

### Steps
1. Clone this repository.
2. Open the project in IntelliJ IDEA.
3. Set up the correct database credentials in `StudentsApp.java`:
    ```java
    private static final String URL  = "jdbc:postgresql://localhost:5432/studentdb";
    private static final String USER = "postgres";
    private static final String PASS = "your_password_here";
    ```

4. Build and run via Maven:
    ```bash
    cd app
    mvn package
    java -cp "target/students-crud-1.0.0.jar;C:\Users\Jack\.m2\repository\org\postgresql\postgresql\42.7.4\postgresql-42.7.4.jar" StudentsApp
    ```


## Video Demonstration

**Link:** _<https://youtu.be/KKFyGgbdYU0>_

## Repo Structure
```
db/
  01_schema.sql
  02_seed.sql
app/
  pom.xml
  src/main/java/StudentsApp.java
README.md
```
