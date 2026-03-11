# Employee Management System

**Project Overview:**  
Employee Management System is a web-based application designed to manage employee records efficiently. Built with **Java, Spring Boot, Hibernate (JPA), and MySQL**, it allows admins to **add, update, delete, and view employee information**, ensuring accurate data management and streamlined operations.

---

## Features
- Add, update, delete, and view employee records  
- RESTful APIs for all CRUD operations  
- Database integration with MySQL  
- Data validation to ensure correct and unique employee details  
- Easy testing using Postman or any REST client  

---

## Technologies Used
- **Backend:** Java, Spring Boot  
- **ORM:** Hibernate (JPA)  
- **Database:** MySQL  
- **API Testing:** Postman  
- **Tools:** Maven, IntelliJ IDEA/Eclipse  

---

## Database Structure

**Employee Table:**

| Column      | Type         |
|------------|-------------|
| id         | INT (PK)    |
| name       | VARCHAR     |
| email      | VARCHAR     |
| department | VARCHAR     |
| salary     | DOUBLE      |

---

## REST API Endpoints

| Method | Endpoint            | Description           |
|--------|-------------------|---------------------|
| GET    | `/employees`        | Retrieve all employees |
| GET    | `/employees/{id}`   | Retrieve employee by ID |
| POST   | `/employees`        | Add a new employee      |
| PUT    | `/employees/{id}`   | Update employee details |
| DELETE | `/employees/{id}`   | Delete employee         |

---

## How to Run the Project
1. Clone the repository:  
```bash
git clone <your-repo-link>
