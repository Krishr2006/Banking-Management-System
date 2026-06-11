# Banking System

A Java-based Banking System developed as a personal learning project while exploring Object-Oriented Programming, software architecture, and database integration.

This project started as a simple console application during my early Java learning journey. As I continued learning Java concepts such as OOP, collections, exception handling, layered architecture, and database connectivity, I gradually transformed the project into a more structured banking application backed by MongoDB.

Today, the project supports user registration, authentication, account management, balance operations, money transfers, transaction tracking, and persistent storage using MongoDB.

---

# Project Journey

When I first started learning Java, I wanted to build a project that would allow me to apply the concepts I was studying rather than simply solving small programming exercises.

The idea was simple:

> Build a basic banking application where users can create an account, login, deposit money, withdraw money, and check their balance.

Initially, the project stored all data in memory using Java collections. This meant that all information disappeared whenever the program was restarted.

As I learned more advanced concepts, I continuously improved the project by introducing:

* Object-Oriented Programming
* Service-based architecture
* Repository pattern
* Transaction tracking
* MongoDB integration
* Data persistence
* Account-to-account fund transfers

The current version represents the final implementation of the project goal I originally set when I began learning Java.

---

# Features

## User Registration

The system allows users to create a new account by providing:

* User ID
* Phone Number
* Email Address
* Account Type
* Initial Deposit Amount

During registration, the system automatically generates:

* A unique Account Number
* A unique 6-digit PIN

All user information is stored permanently in MongoDB.

---

## User Authentication

Users can securely log in using:

* User ID
* PIN

Authentication is performed against data stored in MongoDB.

---

## Account Operations

### Check Balance

Users can view their current account balance at any time.

### Deposit Money

Users can deposit money into their account.

The updated balance is immediately stored in MongoDB.

### Withdraw Money

Users can withdraw funds from their account.

The system validates available balance before processing the withdrawal.

### Transfer Money

Users can transfer funds to another account using the receiver's account number.

The system:

* Verifies the receiver account
* Validates balance availability
* Updates both accounts
* Stores transaction records

---

## Transaction Management

Every banking operation generates a transaction record.

Supported transaction types include:

* Deposit
* Withdraw
* Transfer Sent
* Transfer Received

Transaction history remains available even after restarting the application because records are stored in MongoDB.

---

## Account Details

Users can view account information including:

* User ID
* Phone Number
* Email Address
* Account Number
* Account Type
* Current Balance

---

# Technical Highlights

## Object-Oriented Programming

The project extensively uses:

* Classes
* Objects
* Encapsulation
* Constructors
* Method Abstraction
* Exception Handling

---

## Layered Architecture

The application follows a structured architecture to separate responsibilities.

### Model Layer

Represents business entities.

* User
* Account
* Transaction

### Service Layer

Handles business logic.

* Authentication
* UserRegistrationService
* BankingService
* TransferService

### Repository Layer

Handles communication with MongoDB.

* UserRepository
* TransactionRepository

### Database Layer

Manages database connectivity.

* MongoConnection

---

# Project Structure

```text
Banking-System
│
├── Main.java
│
├── model
│   ├── User.java
│   ├── Account.java
│   └── Transaction.java
│
├── service
│   ├── Authentication.java
│   ├── BankingService.java
│   ├── TransferService.java
│   └── UserRegistrationService.java
│
├── database
│   ├── MongoConnection.java
│   ├── UserRepository.java
│   └── TransactionRepository.java
│
└── MongoDB
```

---

# Database Design

## Users Collection

Stores:

* User ID
* PIN
* Phone Number
* Email
* Account Number
* Account Type
* Balance

---

## Transactions Collection

Stores:

* Account Number
* Transaction Type
* Amount
* Description
* Timestamp

---

# MongoDB Integration

MongoDB is used as the primary data store for:

* User Accounts
* Account Balances
* Transaction History

This allows:

* Persistent storage
* Data recovery after restart
* Real-world database interaction
* Better project scalability

The project also uses unique indexes to ensure:

* Unique User IDs
* Unique Account Numbers
* Unique PINs

---

# Technologies Used

* Java
* MongoDB Community Server
* MongoDB Compass
* MongoDB Java Driver
* VS Code
* Object-Oriented Programming

---

# Learning Outcomes

Through this project I gained practical experience with:

* Java Programming
* Object-Oriented Design
* Collections Framework
* Exception Handling
* Layered Software Architecture
* Repository Pattern
* MongoDB Integration
* CRUD Operations
* Transaction Management
* Data Persistence

More importantly, this project helped me understand how a simple idea can gradually evolve into a structured software application through continuous learning and improvement.

---

# Future Improvements

Possible future enhancements include:

* JavaFX Desktop Interface
* Spring Boot Migration
* REST API Integration
* Password/PIN Encryption
* Admin Dashboard
* Account Statement Export
* Notification System
* Multi-user Session Management

---

## Project Background

This project was originally started during my Java learning journey and was later revisited and completed after gaining a stronger understanding of object-oriented programming, software architecture, and database integration.

It represents my progression from learning core Java concepts to building a complete banking management application with MongoDB integration.

---

# Author

Krish

This project was built as part of my Java learning journey and serves as a practical demonstration of Object-Oriented Programming, software design principles, and database integration using MongoDB.
