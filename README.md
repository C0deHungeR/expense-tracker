Name : Nachiket Sanjay Tonge 
ROll Number : 58 
Registration number : 23070960
Branch : Computer Technology 
Batch : A3


Personal Expense Tracker

A simple full-stack project to track daily expenses using:

Spring Boot (REST API)
H2 In-Memory Database
HTML + CSS + JavaScript (Vanilla Frontend)
This project demonstrates basic CRUD operations without using heavy frontend frameworks — perfect for beginners learning Spring & REST.

Features

✔ Add a new expense
✔ Edit an expense
✔ Delete an expense
✔ View total spend & item count
✔ Table with styling & categories
✔ Uses H2 Database (no setup required)
✔ Responsive UI (HTML + CSS + JS)

Tech Stack
Layer	Technology
Backend	Spring Boot, Spring Data JPA, REST
Database	H2 In-Memory DB
Frontend	HTML, CSS, JavaScript (Vanilla)
Build Tool	Maven
Language	Java 17

Project Structure
Expense-Tracker/
│
├── src/
│   ├── main/
│   │   ├── java/com/module1/expensetracker/
│   │   │   ├── controller/ExpenseController.java
│   │   │   ├── model/Expense.java
│   │   │   ├── repository/ExpenseRepository.java
│   │   │   └── ExpenseTrackerApplication.java
│   │   └── resources/
│   │       ├── static/index.html   ← Frontend UI
│   │       └── application.properties
│   └── test/...
│
├── pom.xml
└── README.md

API Endpoints
Method	Endpoint	Description
GET	/api/expenses	Get all expenses
POST	/api/expenses	Create new expense
GET	/api/expenses/{id}	Get expense by ID
PUT	/api/expenses/{id}	Update expense
DELETE	/api/expenses/{id}	Delete expense

Request Body Example (POST/PUT)

{
  "title": "Pizza",
  "description": "Cheese burst",
  "amount": 250,
  "category": "Food",
  "date": "2025-12-05"
}

How to Run
1️⃣ Clone the repo
git clone https://github.com/<your-username>/expense-tracker.git
cd expense-tracker

2️⃣ Build & Run (Maven)
./mvnw spring-boot:run
or
mvn spring-boot:run

3️⃣ Open in Browser

Frontend will auto load from Spring Boot:
 http://localhost:8080/
4️⃣ View Database (H2 Console)
 http://localhost:8080/h2-console
JDBC URL:
jdbc:h2:mem:expensetracker
