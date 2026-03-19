# Spring Boot JPA Student Data Project

## 📌 Project Description

This project is a basic Spring Boot application created to practice JPA and database mapping.

In this project, a Student entity is created and mapped to a MySQL table using JPA annotations.  
The application demonstrates how to store and retrieve student data from the database.

This project is part of my Spring Boot backend practice.

---

## 🚀 Features

- Spring Boot basic application
- JPA Entity mapping
- MySQL table connection
- Auto generated ID
- Column mapping
- Get all data from database
- Simple backend practice

---

## 🛠 Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- MySQL
- Maven
- Hibernate

---

## 📂 Entity Class Used

```
KodnestStudent.java
```

### Entity Details

- Table name → kodstudent
- Fields:
  - id (Primary Key)
  - name
  - email
  - phone

Example:

```java
@Entity
@Table(name="kodstudent")
public class KodnestStudent {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    int id;

    @Column
    String name;

    @Column
    String email;

    @Column
    String phone;

}
```

---

## 📂 Project Structure

```
GettingAllData/
│
├── entity/
│   └── KodnestStudent.java
│
├── repository/
│
├── controller/
│
├── application.properties
│
└── README.md
```

---

## ▶ How to Run

1. Open project in IDE

- Spring Tool Suite
- IntelliJ
- VS Code

2. Configure database

```
spring.datasource.url=jdbc:mysql://localhost:3306/dbname
spring.datasource.username=root
spring.datasource.password=****
```

3. Run main class

```
SpringBootApplication.java
```

4. Test API in browser / Postman

```
http://localhost:8080
```

---

## 🎯 Learning Purpose

- Learn Spring Boot basics
- Learn JPA annotations
- Learn Entity mapping
- Learn MySQL connection
- Prepare for Backend Developer role

---

## 👨‍💻 Author

Ramudu Gurrapu  
Java Full Stack Developer  
GitHub: https://github.com/Ramudu193  
Email: gurrapuramudu11@gmail.com

---
