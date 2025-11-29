# Task Manager Backend

A Spring Boot backend application with JWT authentication and role-based access control.  
This project provides APIs for user registration, login, and secure access to protected resources.

---

## 🚀 Features
- User **signup** with validation and password encryption
- User **login** with JWT token generation
- Role-based access control (default `ROLE_USER`)
- Stateless authentication using JWT
- CORS enabled for frontend integration
- Swagger UI for API documentation
- H2 database console for development/testing

---

## 📂 Project Structure
src/main/java/com/example/taskmanager/ 
├── config/ # SecurityConfig, JwtAuthenticationFilter, JwtUtils 
├── controller/ # AuthController 
├── dto/ # SignupRequest, LoginRequest, JwtResponse 
├── entity/ # User, Role, ERole 
├── repository/ # UserRepository, RoleRepository 
└── service/ # AuthService


---

## ⚙️ Tech Stack
- **Java 17+**
- **Spring Boot 3**
- **Spring Security**
- **JWT (JSON Web Token)**
- **H2 Database** (dev)
- **Maven**

---

## 🔑 API Endpoints

### Authentication
- **POST** `/api/auth/signup`  
  Registers a new user.  
  **Request body:**
  ```json
  {
    "name": "username",
    "email": "test@gmail.com",
    "password": "123456"
  }

POST /api/auth/login Authenticates user and returns JWT token. 
Request body:
{
"email": "test@gmail.com",
"password": "123456"
}
Response:
{
"token": "jwt-token-here",
"id": 1,
"name": "Chaitanya",
"email": "test@gmail.com"
}

Running the Project
1. Clone the repository
   git clone https://github.com/<your-username>/taskmanager.git
   cd taskmanager
2. Build and run
   mvn spring-boot:run
3. Access endpoints
   API: http://localhost:8080/api/auth/...

Swagger UI: http://localhost:8080/swagger-ui.html

H2 Console: http://localhost:8080/h2-console

Default Roles
Make sure the following roles exist in your database:

ROLE_USER

(Optional) ROLE_ADMIN

You can seed these roles manually or via a data initializer.
