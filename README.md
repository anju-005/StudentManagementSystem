# Student Management System

[![Java](https://img.shields.io/badge/Java-21-informational?style=flat&logo=java&logoColor=white&color=blue)](https://www.oracle.com/java/)
[![MySQL](https://img.shields.io/badge/MySQL-8-informational?style=flat&logo=mysql&logoColor=white&color=orange)](https://www.mysql.com/)
[![License](https://img.shields.io/badge/License-MIT-green)](LICENSE)
[![GitHub Repo Size](https://img.shields.io/github/repo-size/https://github.com/anju-005/StudentManagementSystem)](https://github.com/anju-005/StudentManagementSystem)
[![Last Commit](https://img.shields.io/github/last-commit/https://github.com/anju-005/StudentManagementSystem)](https://github.com/anju-005/StudentManagementSystem/commits/main)

---

## 📌 Project Overview
The **Student Management System** is a **Java console application** connected to a **MySQL database** that allows users to:

- Add students  
- View students  
- Update student information  
- Delete students  

It demonstrates **JDBC connectivity**, **CRUD operations**, and **database management**.

---

## 🛠️ Technologies Used
- **Java 21**  
- **MySQL 8**  
- **Eclipse IDE**  
- **JDBC API**  

---

## 🚀 Features
- Add new student with name, age, and grade  
- View all students in a tabular format  
- Update student details by ID  
- Delete student by ID  
- Data is stored in MySQL database

---

## ⚡ How to Run

1. Clone the repository:  
```bash
git clone https://github.com/anju-005/StudentManagementSystem.git

2. Import project in Eclipse

3. Add MySQL Connector JAR to your build path

4. Update database credentials in StudentManager.java if needed:
       private static final String URL = "jdbc:mysql://localhost:3306/studentdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
       private static final String USER = "appuser";
       private static final String PASS = "your_password";
5. Run StudentManager.java as Java Application

6. Or use the runnable JAR:
       java -jar StudentManagementSystem.jar
       
📊 Database Structure

Database: studentdb
Table: students
   
| Column | Type         | Description                 |
| ------ | ------------ | --------------------------- |
| id     | INT          | Primary key, auto-increment |
| name   | VARCHAR(100) | Student name                |
| age    | INT          | Student age                 |
| grade  | VARCHAR(10)  | Student grade               |
   
   
 📂 Project Structure
StudentManagementSystem/
├── src/
│   └── myapp/
│       └── StudentManager.java
├── lib/
│   └── mysql-connector-java-x.x.x.jar
├── StudentManagementSystem.jar
└── README.md
 
 📝 License

This project is licensed under the MIT License.

## 🌟 Author
**Anjali** – [GitHub Profile](https://github.com/anju-005)
