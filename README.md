# 🏦 Banking System API

A secure RESTful Banking System built with Spring Boot.  
This project allows users to manage accounts and perform financial transactions such as deposit, withdraw, and transfer between accounts.

---

## 🚀 Features

- 🔐 JWT Authentication & Authorization
- 👤 User Registration & Login
- 🏦 Account Creation & Management
- 💰 Deposit Money
- 💸 Withdraw Money
- 🔁 Transfer Between Accounts
- 📜 Transaction History
- ✅ Validation & Custom Exception Handling
- 🔄 Transactional Operations using @Transactional

---

## 🛠 Tech Stack

- Java 17+
- Spring Boot
- Spring Security
- JWT
- Spring Data JPA
- PostgreSQL
- Maven

---

## 🔐 Security

- Stateless authentication using JWT
- Protected endpoints
- Secure transaction processing

---

## 🧠 Business Logic Highlights

- Prevents transferring to the same account
- Prevents negative or zero transactions
- Checks account ownership before operations
- Ensures atomic transfers using @Transactional
- Stores balance after each transaction

---

## 📂 API Endpoints

🏦 Account
- POST /account/create-account – Create a new bank account
- GET /account/{accountNumber} – Get account details
- GET /account/my-accounts – Get all accounts of logged-in user

### Authentication
- POST /register
- POST /login

### Transactions
- POST /transaction/deposit/{accountNumber}
- POST /transaction/withdraw/{accountNumber}
- POST /transaction/transfer


---

## 👨‍💻 Author

Omar Alsaleh
