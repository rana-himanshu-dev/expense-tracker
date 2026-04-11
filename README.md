# Expense Tracker

A Java console application to track personal expenses.
Built as a learning project to understand Java backend development.

## Milestones
- Milestone 1 - Console App with in-memory storage
- Milestone 2 - File-based JSON persistence  
- Milestone 3 - MySQL database with JDBC and DAO pattern
- Milestone 4 - REST API with Spring Boot (coming soon)

## Tech Stack
- Java 23
- MySQL
- JDBC
- Maven

## Architecture
- 3 Layer Architecture (UI, Service, DAO)
- DAO Design Pattern
- Interface based programming

## How to Run
1. Clone the repository
2. Create MySQL database named ExpenseTracker
3. Create expenses table:
CREATE TABLE expenses(
id INT PRIMARY KEY AUTO_INCREMENT,
amount DOUBLE,
category VARCHAR(255),
note VARCHAR(255)
);
4. Update credentials in DatabaseConnection.java
5. Run Main.java

## Author
Himanshu Rana - BCA Final Year Student
Learning Java Backend Development
