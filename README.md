# 🎓 StudentSync – Advanced College Management Portal

StudentSync is a robust, full-stack college management system built with **Spring Boot** and **MySQL**. It provides a centralized platform for managing students, academic classes, subject enrollments, and library book allotments in a clean, scalable architecture.

### Standout Feature: Dual-Version Capability (V1 ↔ V2)
Administrators can seamlessly switch between a **Classic (V1)** view and an **Advanced (V2)** view using a simple backend configuration property. This feature-toggle approach enables safe feature rollouts and instant rollbacks without any data loss.

## 🚀 Key Features

### 📋 Master Data List
A centralized administrative dashboard displaying all essential information in a single, easy-to-scan table:
- Student Roll Number
- Name
- Mobile Number (V2 only)
- Assigned Class
- Enrolled Subjects (with badge-style indicators)
- Assigned Books (V2 only)

### 🔄 Feature Versioning & Soft Rollback
Controlled via `app.version` configuration:

| Mode              | Version 1 (Classic)                          | Version 2 (Advanced)                          |
|-------------------|---------------------------------------------|-----------------------------------------------|
| Library Management| Hidden                                      | Full CRUD operations                          |
| Book Assignment   | Not available                               | Assign/return books directly from master list |
| Mobile Number     | Hidden                                      | Visible and editable                          |
| UI Complexity     | Simplified                                  | Full-featured modern dashboard                |

### 📚 Library Management System (V2 only)
- Manage digital inventory of library books
- Assign books to students with one click
- Return/unassign books directly from the master list

### 🏛️ Academic Organization
- **Class Management**: Organize students by departments (e.g., CSBS, AIDS, CSE)
- **Subject Enrollment**: Assign multiple subjects per student with dynamic badge UI

## 🛠️ Tech Stack

- **Backend**: Java 17, Spring Boot 3.4.1
- **Database**: MySQL 8.0
- **Schema Management**: Liquibase
- **ORM**: Spring Data JPA
- **Frontend**: Vanilla JavaScript, HTML5, CSS3 (modern responsive dashboard)
- **Build Tool**: Maven

## 📥 Installation & Setup

### 1. Clone the Repository
```bash
git clone https://github.com/YourUsername/StudentSync.git
cd StudentSync
2. Configure the Database
Edit src/main/resources/application.properties with your MySQL credentials:

propertiesspring.datasource.url=jdbc:mysql://localhost:3306/student_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=validate  # Liquibase handles schema

Ensure MySQL is running and the database student_db exists (Liquibase will create tables on first run).
3. Select Application Version
In application.properties, set the desired mode:
properties# For Advanced mode (full features)

app.version=2

# For Classic mode (rollback/simplified view)
# app.version=1

4. Run the Application

Bashmvn spring-boot:run
