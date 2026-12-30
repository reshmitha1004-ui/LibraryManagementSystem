# Library Management System

## Project Description
The Library Management System is a Java application developed to manage book records efficiently. It allows users to add, view, search, sort, update and delete books. The application also supports saving and loading book records using file processing.

## Technologies Used
- Java
- Visual Studio Code
- Java Collections Framework
- File I/O

## Features
1. Add Book
2. View All Books
3. Search Book by ID
4. Sort Books by Title
5. Sort Books by Author
6. View Available Books
7. Update Book Details
8. Delete Book
9. Save and Load Book Records
10. Input Validation and Exception Handling

## Java Concepts Used
- List – Stores book records.
- Set – Maintains unique book IDs.
- Map – Searches books using their IDs.
- Generics – Creates reusable data storage.
- Comparator – Sorts books by title and author.
- Lambda Expressions – Supports sorting operations.
- Stream API – Filters and processes book records.
- Optional – Handles book searches safely.
- File I/O – Saves and loads book records.
- Exception Handling – Handles errors and invalid operations.
- Classes and Objects
- Methods and Encapsulation

## Project Structure
- app – Main application
- model – Book class
- service – Library management operations
- util – Generic repository and file processing
- exception – Custom exception handling
- data – Stores book records
- screenshots – Program output screenshots
- video – Execution video

## How to Run

### Compile the Project
```bash
javac -d . app/Main.java model/*.java service/*.java util/*.java exception/*.java
