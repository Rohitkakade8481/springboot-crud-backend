# Spring Boot CRUD Backend

## Description
This project is a RESTful CRUD API built using Spring Boot.

## Tech Stack
- Java
- Spring Boot
- JPA
- MySQL

## Features
- Create
- Read
- Update
- Delete

 ##📂 Project Structure

springboot-crud-backend
│
├── src/main/java
│ ├── controller
│ ├── service
│ ├── repository
│ ├── model
│
└── src/main/resources
└── application.properties


---

# ⚙️ How to Run the Project

## Step 1: Clone Repository

```bash
git clone https://github.com/Rohitkakade8481/springboot-crud-backend.git
Step 2: Navigate to Project Folder
cd springboot-crud-backend
Step 3: Configure Database
Open application.properties and update your MySQL configuration:

spring.datasource.url=jdbc:mysql://localhost:3306/your_database_name
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
⚠ Make sure MySQL server is running before starting the application.

Step 4: Run the Application
Using Maven:

mvn spring-boot:run
OR run the main Spring Boot application class from your IDE.

🌐 Server Information
Default Port: 8080

Base URL:
http://localhost:8080

📌 REST API Endpoints

🔹 1. Get All Users
Method: GET
http://localhost:8080/users

🔹 2. Get User By ID
Method: GET
http://localhost:8080/users/{id}

Example:
http://localhost:8080/users/1

🔹 3. Create New User
Method: POST

http://localhost:8080/users
Request Body (JSON)
{
  "name": "Rohit",
  "email": "rohit@gmail.com",
  "age": 28
}

🔹 4. Update User
Method: PUT
http://localhost:8080/users/{id}

Example:
http://localhost:8080/users/1
Request Body (JSON)
{
  "name": "Updated Name",
  "email": "updated@gmail.com",
  "age": 28
}

🔹 5. Delete User
Method: DELETE
http://localhost:8080/users/{id}
Example:
http://localhost:8080/users/1

🧪 How to Test the API
You can test APIs using:

Postman

Browser (Only GET APIs)

📊 Features
✔ Create User
✔ Read All Users
✔ Read User By ID
✔ Update User
✔ Delete User
✔ MySQL Database Integration
✔ Clean Layered Architecture
✔ RESTful API Design


👨‍💻 Author
Rohit Kakade

⭐ If you found this project helpful, please give it a star on GitHub!

---


