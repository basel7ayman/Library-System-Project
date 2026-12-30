# Library Management System

A console-based Library Management System built with Java and MySQL. The application manages library operations through role-based access for customers, librarians, and administrators.

## Features

- **User Authentication** — Registration, login, password management, and account activation.
- **Role-Based Access Control** — Separate permissions and operations for customers, librarians, and administrators.
- **Book and Item Management** — Add, remove, search, and display books, magazines, and DVDs.
- **Borrowing Management** — Borrow items, track active loans, and manage return operations.
- **Due Date and Fine Calculation** — Automatic due dates and overdue fine calculations based on item type.
- **Customer Management** — View borrowing records and manage customer accounts.
- **Library Reports** — Generate reports for item distribution, borrowing statistics, and collected fines.
- **Configurable Loan Rules** — Administrators can modify loan periods and daily fines for each item type.

## Technologies

- Java 17
- MySQL
- JDBC
- Object-Oriented Programming (OOP)
- Java Collections Framework
- Java Streams API
- Exception Handling

## Project Architecture

The application follows a layered structure to separate responsibilities:

- **Model** — Represents application entities using classes, inheritance, and abstraction.
- **DAO** — Handles database operations using JDBC and SQL.
- **Service** — Manages business logic and application rules.
- **Exception** — Contains custom exceptions for handling application-specific errors.
- **Main** — Handles application execution and console interaction.

## Learning Objectives

This project demonstrates practical application of Java OOP principles, database integration, JDBC, SQL queries, exception handling, collections, and layered application design.
