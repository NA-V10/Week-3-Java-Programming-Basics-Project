📚 Library Management System (Java, Console-Based)

A simple yet robust console-based Library Management System built using Java, Object-Oriented Programming, File I/O, and Collections.
This project is part of Week 3 – Java Programming Basics, demonstrating real-world application of Java fundamentals.

🚀 Features
```code
📘 Book Management

Add new books

View all books

Search by title/author

Borrow books with due date

Return books

Automatic overdue detection

👤 Member Management

Register new members

Track borrowed books

Prevent invalid borrowing

💾 Data Persistence

Books and members stored in:

data/books.txt
data/members.txt


Automatically creates folders/files if missing

📊 Statistics

Total books

Books available

Books borrowed

Overdue books

Total members
```

🛠 Core Concepts Used
```code
Classes & Objects

Encapsulation

ArrayList

File Handling (Serialization)

Exception Handling

Console Menu System

Input validation
```

🏗️ Project Structure

```code
week3-library-system/
│── data/
│   ├── books.txt
│   └── members.txt
│
│── src/
│   └── main/
│       └── java/
│           └── library/
│               ├── Main.java
│               ├── Book.java
│               ├── Member.java
│               ├── Library.java
│               └── FileHandler.java
│
│── README.md
│── pom.xml
│── .gitignore
```

▶️ How to Run the Project

Option 1 — Run Using Java (No Maven Needed)

1. Navigate to project root:
```bash
cd week3-library-system
```
2. Compile:
```bash
javac -cp src/main/java src/main/java/library/*.java
```

3. Run:
```bash
java -cp src/main/java library.Main
```
Option 2 — Run Using Maven

1. Compile:
```bash
mvn compile
```
2. Run:
```bash
mvn exec:java -Dexec.mainClass="library.Main"
```

📝 Sample Output
```code
=== LIBRARY MANAGEMENT SYSTEM ===
1. Add Book
2. View Books
3. Register Member
4. Borrow Book
5. Return Book
6. Statistics
7. Exit
Enter choice:
```

🧠 Learning Outcomes

By completing this project, you gain experience in:
```code
✔ Designing OOP models
✔ Implementing console menus
✔ Managing collections using ArrayList
✔ Working with files for persistent data
✔ Handling user input safely
✔ Applying Java exception management
✔ Writing modular and maintainable code
```

📈 Future Improvements (Optional Enhancements)
```code
Export reports to CSV

Add admin login system

Implement book reservation feature

JSON or database storage

JavaFX GUI version

Sorting and filtering options
```

👨‍💻 Author

Naveen B
Week 3 – Java Programming Basics Project (2025)
Built as part of foundational back-end development practice.