
# 🚀 HQL Developer Management System

A **Java Hibernate (JPA) based console application** that performs **CRUD operations using HQL (Hibernate Query Language)** on a `Developer` entity.
This project demonstrates **real-time backend concepts** such as entity mapping, HQL queries, transactions, and database interaction.

---

## 📌 Project Overview

The **HQL Developer Management System** allows users to:

* Insert new developer records
* Update developer details using HQL
* Delete one or all developers
* Fetch developer data from the database

This project is designed to understand how **HQL works in real-time backend applications** and how data is managed using **JPA + Hibernate**.

---

## 🛠️ Technologies Used

* **Java**
* **Hibernate (JPA)**
* **HQL (Hibernate Query Language)**
* **MySQL / PostgreSQL** (configurable)
* **Eclipse IDE**
* **Git & GitHub**

---

## 🧱 Project Structure

```
HqlOperations
│
├── src
│   ├── com.jsp.HqlOperations.Entity
│   │   └── Developer.java
│   │
│   └── com.jsp.HqlOperations.Driver
│       ├── InsertDriver.java
│       └── DeveloperDriver.java
│
├── META-INF
│   └── persistence.xml
│
└── README.md
```

---

## 🧩 Entity Class – Developer

```java
@Entity
public class Developer {
    @Id
    private int id;
    private String name;
    private double salary;
    private String gender;
    private String skill;
}
```

### 🔹 Explanation

* `@Entity` → Maps class to database table
* `@Id` → Primary key
* Each object represents one developer record in DB

---

## ⚙️ Functionalities (Menu Driven)

### ✅ Insert Developer

* Adds new developer record to database

### ✅ Update Developer

Using **HQL Update Queries**:

* Update name by ID
* Update gender by ID
* Update salary by ID
* Update name & gender together

### ✅ Delete Developer

* Delete single developer by ID
* Delete all developers

### ✅ Display Developer

* Display all developers
* Display developer by ID

---

## 🔍 Sample HQL Queries Used

### Update Name

```java
update Developer d set d.name=?1 where d.id=?2
```

### Update Salary

```java
update Developer d set d.salary=?1 where d.id=?2
```

### Delete By ID

```java
delete from Developer d where d.id=?1
```

### Fetch All Records

```java
from Developer
```

---

## 🔄 Transaction Management

All **insert, update, delete operations** are wrapped inside:

```java
EntityTransaction et = em.getTransaction();
et.begin();
et.commit();
```

This ensures:

* Data consistency
* Rollback safety
* Real-time database integrity

---

## 📂 persistence.xml Configuration

* Persistence Unit: `pg`
* Hibernate manages DB connection
* Dialect configurable for MySQL / PostgreSQL

---

## 🧠 Real-Time Use Case

This project simulates **real-world backend systems**, such as:

* Employee Management System
* HR Portal
* Admin Dashboard
* ERP Applications

In real projects:

* Console menu → Web UI / REST API
* Scanner input → HTTP Request / JSON
* HQL → DAO / Repository Layer

---

## 💡 Why HQL is Used

* Database independent
* Faster bulk operations
* Object-oriented querying
* Used widely in enterprise applications

---

## 🎯 Learning Outcomes

Through this project, I learned:

* Hibernate entity mapping
* Writing HQL queries
* Performing CRUD using HQL
* Managing transactions
* Using EntityManager & Persistence Unit
* Uploading project to GitHub using Git CLI

---

## 📌 Future Enhancements

* Convert to **Spring Boot**
* Add **REST APIs**
* Integrate **Swagger**
* Add **UI (React / Angular)**
* Implement **Pagination & Sorting**

---

## 👨‍💻 Author

**Nikhil Pawar**
Software Engineering Graduate
Java | Hibernate | SQL | Backend Development

---

## ⭐ GitHub Repository

If you like this project, give it a ⭐ on GitHub!

---

### ✅ How to Add This README

1. Create file:

```bat
README.md
```

2. Paste content
3. Run:

```bat
git add README.md
git commit -m "Added project README"
git push
```

---

If you want next:

* 🔹 **Short README (1-page)**
* 🔹 **Interview explanation version**
* 🔹 **Spring Boot conversion**
* 🔹 **SQL schema**

Just tell me 👍
