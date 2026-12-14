# Project Architecture: Shape Hierarchy System

## 1. Overview
**Shape Hierarchy System** is a console application built with **Pure Java (no frameworks)**. The main goal is to master Object-Oriented Programming (OOP) core concepts: Inheritance, Polymorphism, Abstraction, and Interfaces, before moving on to more complex architectures.

## 2. Architectural Pattern
- **Package by Feature**: Organized by domain (`shape`).
- **Layered Architecture**:
  - `domain`: Entities (Abstract classes and subclasses) and Interfaces.
  - `application`: Services (use cases like calculating area/perimeter).
  - `infra`: In-memory repositories and persistence details.
- **Global Infrastructure**: Cross-cutting utilities and exceptions isolated in the root `infra` folder.

## 3. Directory Structure

```text
03-shape-hierarchy-core/
│
├── .github/
│   └── workflows/
│       ├── block-direct-pr.yml      # Main branch protection
│       ├── cd.yml                   # Continuous Delivery Pipeline
│       └── ci.yml                   # Continuous Integration Pipeline
│
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/
│   │           └── hardy/
│   │               └── shapes/
│   │                   ├── ShapeApplication.java    # Entry point (Main / Menu)
│   │                   │
│   │                   ├── infra/                   # Global concerns
│   │                   │   ├── exception/
│   │                   │   │   ├── GlobalExceptionHandler.java
│   │                   │   │   └── InvalidShapeException.java
│   │                   │   └── util/
│   │                   │       └── ConsoleUtils.java
│   │                   │
│   │                   └── shape/                   # Feature: Shapes
│   │                       ├── domain/
│   │                       │   ├── entity/
│   │                       │   │   ├── Shape.java (Abstract)
│   │                       │   │   ├── Circle.java
│   │                       │   │   ├── Rectangle.java
│   │                       │   │   └── Triangle.java
│   │                       │   └── interface/
│   │                       │       └── Calculable.java
│   │                       ├── infra/
│   │                       │   └── repository/
│   │                       │       └── ShapeRepository.java
│   │                       └── application/
│   │                           └── service/
│   │                               └── ShapeService.java
│   │
│   └── test/
│       └── java/
│           └── com/
│               └── hardy/
│                   └── shapes/
│                       └── shape/
│                           └── ShapeServiceTest.java
│
├── .env.example
├── .gitignore
├── Dockerfile
├── LICENSE
├── README.md
├── arq.md
└── pom.xml