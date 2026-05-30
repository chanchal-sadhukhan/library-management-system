# Library Management System

## Features

- Book Management
- Patron Management
- Lending Process
- Reservation System
- Recommendation Engine
- Multi-Branch Support

## Design Patterns

### Strategy Pattern
Used for:
- Book Search
- Recommendations

### Observer Pattern
Used for:
- Reservation Notifications

### Factory Pattern
Used for:
- Entity Creation

### Singleton Pattern
Used for:
- Library Registry

## SOLID Principles

- Single Responsibility Principle
- Open Closed Principle
- Liskov Substitution Principle
- Interface Segregation Principle
- Dependency Inversion Principle

## Run

mvn clean compile

mvn test

mvn exec:java