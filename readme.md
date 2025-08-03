# Hospital Management System - Add Patient Form

This project is a part of the **Code Clause Internship - August 2025**. It is a simple Java Swing-based GUI application that allows hospital staff to register new patients and store their information in a MySQL database.

---

## 🛠️ Technologies Used
- Java
- Swing (for GUI)
- MySQL
- JDBC (Java Database Connectivity)

---

## 📋 Features
- User-friendly form to input patient details:
  - First Name
  - Last Name
  - Date of Birth (YYYY-MM-DD)
  - Gender
  - Address
  - Phone
  - Email
- Stores the entered data into a MySQL database (`hospital_db`)
- Shows confirmation message after successful insertion
- Displays error message if something goes wrong

---

## 🗃️ Database Setup

### 📌 Step 1: Create Database and Table

Run the following SQL commands in your MySQL environment:

```sql
CREATE DATABASE hospital_db;

USE hospital_db;

CREATE TABLE Patients (
    id INT AUTO_INCREMENT PRIMARY KEY,
    first_name VARCHAR(50),
    last_name VARCHAR(50),
    dob DATE,
    gender VARCHAR(10),
    address VARCHAR(100),
    phone VARCHAR(15),
    email VARCHAR(100)
);
