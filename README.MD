# PMC — Mission Control System

**Course:** Software Engineering  
**Instructor:** Dr. Shirin

## 👥 Team Members (Developers)

- Khondamir A.
- Leonard B.
- Alisher K.
- Roman M.

---

## 📌 Project Description

PMC [Private M. Co.] (Mission Control System) is a Java console application built using a **layered architecture similar to Spring style**.

The project demonstrates practical usage of:

- Variables of different data types
- Constants and configuration separation
- Conditional statements (if, nested if, ternary)
- Loops (for, while, do-while, nested loops)
- Methods and encapsulation
- Static configuration
- Recursion
- User interaction using Scanner and switch-case
- Clean separation of layers (controller, service, repository, model, config)

---

## 🧱 Project Architecture (Spring-style layered)

```
main → controller → service → repository
                    ↓
                   model
config & security (used by service)
```

| Layer | Responsibility |
|---|---|
| controller | User interaction, menu, Scanner, switch |
| service | Business logic, loops, conditions, recursion |
| repository | Data storage and retrieval |
| model | Entities and variables |
| config | Constants and initial data |
| security   | Authentication, roles, password handling, environment variables |
---

## ▶️ How to Run

1. Open the project in IntelliJ IDEA
2. Make sure Gradle is loaded
3. Run:

```
uz.aut.pmc.controller.MainController
```

Or via terminal:

```
./gradlew run
```

---

## 🧪 Demonstrated Concepts by Steps

| Step | Implementation |
|---|---|
| Step 3 | 20 variables in `Department` model |
| Step 4 | if, nested if, ternary in `MissionService` |
| Step 5 | for, while, do-while, nested loops |
| Step 6 | Methods, static config, recursion |
| Step 7 | Scanner, switch-case menu in controller |

This project successfully fulfills all requirements across the following steps (2nd semester):

| Step | Requirement | Implementation in PMC |
|---|---|---|
| **Step 1** | **Basics & Logic** | Complex use of variables, constants, and nested loops for transport management. |
| **Step 2** | **OOP Principles** | Inheritance and polymorphism implemented via the `Role` hierarchy (`CommanderRole`, `OperatorRole`). |
| **Step 3** | **Exception Handling** | A robust diagnostic system in `MissionScene` using 4 distinct `try-catch` blocks and a `finally` block for recovery. |
| **Step 4** | **GUI Development** | Full migration to **JavaFX 23** with custom CSS styling and `Timeline` animations. |
| **Step 5** | **Modular Design** | Strict package organization (`uz.aut.pmc.*`) and clean cross-package dependency management. |

---

## ⚙️ Configuration

All threshold values and menu text are stored in:

```
config/AppConfig.java
```

This separates business logic from configuration.

---

## 💡 Key Design Idea

The project follows **clean layered architecture**, where:

- Controller never works with data directly
- Service contains all logic
- Repository handles storage
- Model represents entities
- Config holds constants and initial setup
- Security manages authentication, roles, and password handling using environment variables

This structure mimics real-world Spring Boot applications.

---

## 📚 Technologies

- Java
- Gradle
- Layered Architecture
- Object-Oriented Programming (OOP)
- Console-based UI (Scanner, switch-case)
- Environment Variables for secure configuration
- Basic Security practices inspired by OWASP and NIST

---

## ✅ Result

This project is not only a functional console application but also a demonstration of proper software architecture and clean code principles.


## 🆕 UPDATE — 08.02.2026 — Security, Authentication & Architecture Upgrade

In this update, the project was significantly improved by introducing a basic security layer, role-based access, and aligning parts of the implementation with OWASP and NIST security recommendations.

## 🆕 Latest Major Updates (May 6, 2026)

*   **JavaFX Migration**: The system now features a professional dark-themed graphical interface with ASCII-based mission animations.
*   **System Resilience**: Added the `captureServiceLogs` feature, which uses `ByteArrayOutputStream` to safely intercept and display service logs in the UI while handling potential crashes.
*   **Conflict Resolution**: Successfully synchronized complex merge conflicts in the security layer to preserve inheritance structures.
* 
### 🔐 Authentication & Authorization

- Added AuthController for user authentication
- Implemented User model with roles
- Role-based access to mission actions
- Login flow before accessing the system

### 🛡️ Password Security (OWASP / NIST inspired)

The password handling approach was redesigned according to widely accepted security practices:

- Password hashing (no plain text storage)
- Use of Salt for each password
- Use of Pepper stored outside the code
- Hash comparison during authentication

Security practices were inspired by:
- OWASP recommendations for password storage
- NIST digital identity guidelines

### 🌱 Environment Variables

Sensitive values such as Pepper and security parameters are not hardcoded.

They are loaded using environment variables, demonstrating separation of configuration from source code and improving security design.

### 🧠 Architectural Improvements

- Introduced Dependency Injection between Main, MissionController, and MissionService
- Ensured that only one instance of MissionService exists across the application
- Fixed repository initialization issue (initTransports() now affects the correct service instance)
- Strengthened layered architecture to be closer to real Spring-style design

### 🧩 OOP & Design Reinforcement

This update also strengthened:

- Encapsulation in security and model classes
- Abstraction between authentication, controller, and service layers
- Proper responsibility separation between components

---

This update moved the project from a simple console application to a system that demonstrates real-world architectural thinking, security awareness, and professional OOP design.