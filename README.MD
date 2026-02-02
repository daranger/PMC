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

PMC (Mission Control System) is a Java console application built using a **layered architecture similar to Spring style**.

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
controller  →  service  →  repository
                     ↓
                    model
config (used by service)
```

| Layer | Responsibility |
|---|---|
| controller | User interaction, menu, Scanner, switch |
| service | Business logic, loops, conditions, recursion |
| repository | Data storage and retrieval |
| model | Entities and variables |
| config | Constants and initial data |

---

## ▶️ How to Run

1. Open the project in IntelliJ IDEA
2. Make sure Gradle is loaded
3. Run:

```
uz.aut.pmc.controller.Main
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

This structure mimics real-world Spring Boot applications.

---

## 📚 Technologies

- Java
- Gradle
- Layered Architecture

---

## ✅ Result

This project is not only a functional console application but also a demonstration of proper software architecture and clean code principles.
