# Hotel Management System

## Project Description
The Hotel Management System is a Java-based console application developed using JDBC and MySQL. It helps hotel receptionists manage customer room bookings through database operations.

## Features
- Add new room bookings
- View all bookings
- Search bookings by Booking ID
- Update existing booking details
- Delete bookings when customers cancel
- Menu-driven console interface

## Technologies Used
- Java
- JDBC
- MySQL
- MySQL Connector/J
- VS Code / Antigravity

## Database Details
**Database:** `hotel_db`

**Table:** `bookings`

| Column | Data Type |
|---|---|
| booking_id | INT (Primary Key, Auto Increment) |
| customer_name | VARCHAR(50) |
| room_number | INT |
| room_type | VARCHAR(30) |
| number_of_days | INT |
| total_amount | DOUBLE |

## Project Structure
```text
HotelJDBC/
├── HotelManagementSystem.java
├── mysql-connector-j-9.3.0.jar
├── README.md
└── .gitignore
```

## Database Setup

Create the database:

```sql
CREATE DATABASE hotel_db;
USE hotel_db;

CREATE TABLE bookings (
    booking_id INT PRIMARY KEY AUTO_INCREMENT,
    customer_name VARCHAR(50),
    room_number INT,
    room_type VARCHAR(30),
    number_of_days INT,
    total_amount DOUBLE
);
```

## JDBC Configuration

Update the MySQL username and password in `HotelManagementSystem.java` according to your local MySQL configuration.

Never upload your actual database password to GitHub.

## How to Run

Compile:

```powershell
javac -cp ".;mysql-connector-j-9.3.0.jar" HotelManagementSystem.java
```

Run:

```powershell
java -cp ".;mysql-connector-j-9.3.0.jar" HotelManagementSystem
```

## Learning Outcomes
- Understanding JDBC connectivity
- Performing CRUD operations
- Using PreparedStatement and ResultSet
- Connecting Java applications with MySQL
- Handling database records using Java

## Author
Java Developer | JDBC & MySQL Project