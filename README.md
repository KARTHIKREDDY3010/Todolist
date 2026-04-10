-> Todo Application (Spring Boot + MySQL)
📖 Overview

A backend-based Todo Application built using Spring Boot and MySQL.
This application allows users to manage their daily tasks with features like authentication and task tracking.

🚀 Features
🔐 User Registration & Login
📝 Create, Update, Delete Todos
📊 Task Status Management (TODO, ONGOING, COMPLETED)
🔄 RESTful API Design
⚠️ Exception Handling & Validation
🗄️ Database Integration using JPA & Hibernate
🛠️ Tech Stack
Backend: Java, Spring Boot
Database: MySQL
ORM: Hibernate (JPA)
Build Tool: Maven
Testing: Postman
🏗️ Project Structure
src/main/java/com/example/todo
│── controller     # REST Controllers
│── service        # Business Logic
│── repository     # JPA Repositories
│── model          # Entity Classes
│── exception      # Custom Exceptions
│── config         # Configurations
🗄️ Database Schema
👤 Users Table
CREATE TABLE users (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100),
    email VARCHAR(100) UNIQUE,
    password VARCHAR(255)
);
📝 Todos Table
CREATE TABLE todos (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(255),
    description TEXT,
    status VARCHAR(20),
    user_id BIGINT,
    FOREIGN KEY (user_id) REFERENCES users(id)
);
🔗 API Endpoints
👤 Authentication APIs
Method	Endpoint	Description
POST	/api/auth/register	Register User
POST	/api/auth/login	Login User
📝 Todo APIs
Method	Endpoint	Description
POST	/api/todos	Create Todo
GET	/api/todos	Get All Todos
GET	/api/todos/{id}	Get Todo by ID
PUT	/api/todos/{id}	Update Todo
DELETE	/api/todos/{id}	Delete Todo
⚙️ Configuration

Update application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/tododb
spring.datasource.username=root
spring.datasource.password=yourpassword

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
▶️ Getting Started
1️⃣ Clone the Repository
git clone https://github.com/your-username/todo-app.git
2️⃣ Create Database
CREATE DATABASE tododb;
3️⃣ Run Application
mvn spring-boot:run
🧪 API Testing

Use tools like:

Postman
Thunder Client
📌 Sample Request
POST /api/todos

{
  "title": "Learn Spring Boot",
  "description": "Complete project",
  "status": "TODO"
}
💡 Future Improvements
🔑 JWT Authentication
📄 Swagger API Documentation
📄 Pagination & Sorting
🐳 Docker Deployment
👨‍💻 Author

Karthik Reddy

⭐ Support

If you like this project, give it a ⭐ on GitHub!
