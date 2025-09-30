# Java Banking System - OOP Implementation

A complete banking system built in Java demonstrating Object-Oriented Programming principles through real-world banking operations.

## 📖 Table of Contents
- [Overview](#overview)
- [Features](#features)
- [OOP Concepts](#oop-concepts)
- [System Architecture](#system-architecture)
- [Installation & Setup](#installation--setup)
- [How to Use](#how-to-use)
- [Code Structure](#code-structure)
- [Class Documentation](#class-documentation)
- [Sample Output](#sample-output)
- [Future Enhancements](#future-enhancements)

## 🎯 Overview

This project is a fully functional banking system simulation that implements core banking operations using Java. It demonstrates the four pillars of Object-Oriented Programming: **Encapsulation**, **Inheritance**, **Polymorphism**, and **Abstraction**.

The system manages multiple account types, processes transactions, maintains transaction history, and provides an interactive command-line interface for users.

## ✨ Features

### Account Management
- **Create Savings Accounts** with custom interest rates
- **Create Checking Accounts** with overdraft protection
- **Unique account number generation** (SAV/CHK prefix with auto-increment)
- **Account information display** with detailed formatting

### Transaction Operations
- **Deposits** - Add funds to any account
- **Withdrawals** - Remove funds with validation
- **Transfers** - Move money between accounts seamlessly
- **Interest Application** - Calculate and apply interest to savings accounts
- **Transaction History** - Complete audit trail with timestamps

### Security & Validation
- ✅ Positive amount validation
- ✅ Insufficient funds checking
- ✅ Minimum balance enforcement (Savings: $100)
- ✅ Overdraft limit validation
- ✅ Account existence verification

## 🏗️ OOP Concepts

### 1. Encapsulation
```java
private String accountNumber;
private String accountHolder;
protected double balance;
```
- Private fields protect data integrity
- Public methods provide controlled access
- Getters expose only necessary information

### 2. Inheritance
```
Account (Abstract Base Class)
    ├── SavingsAccount
    └── CheckingAccount
```
- Common functionality in parent class
- Specialized behavior in child classes
- Code reusability and maintainability

### 3. Polymorphism
```java
// Method Overriding
@Override
public boolean withdraw(double amount) {
    // Different implementation for each account type
}
```
- Same method name, different behaviors
- Runtime polymorphism through inheritance
- Type-specific implementations

### 4. Abstraction
```java
abstract class Account {
    public abstract void displayAccountInfo();
}
```
- Abstract methods define contracts
- Implementation details hidden
- Focus on "what" not "how"

## 🗂️ System Architecture

```
┌─────────────────────────────────────┐
│          Bank (Main)                │
│  - Entry point                      │
│  - User interface                   │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│         BankSystem                  │
│  - Account management               │
│  - Transfer operations              │
│  - Account creation                 │
└──────────────┬──────────────────────┘
               │
               ▼
┌─────────────────────────────────────┐
│      Account (Abstract)             │
│  - deposit()                        │
│  - withdraw()                       │
│  - Transaction history              │
└──────────┬──────────────┬───────────┘
           │              │
           ▼              ▼
    ┌─────────────┐  ┌──────────────┐
    │  Savings    │  │  Checking    │
    │  Account    │  │  Account     │
    └─────────────┘  └──────────────┘
```

## 🚀 Installation & Setup

### Prerequisites
- **Java JDK 8 or higher** installed
- Terminal/Command Prompt access
- Text editor or IDE (optional)

### Step 1: Save the Code
Save the Bank.java file to your local directory.

### Step 2: Compile
Open terminal in the directory and run:
```bash
javac Bank.java
```

### Step 3: Run
Execute the compiled program:
```bash
java Bank
```

### Using an IDE
1. **Eclipse/IntelliJ IDEA/VS Code**
2. Create new Java project
3. Add Bank.java to src folder
4. Run the main method in Bank class

## 💡 How to Use

### Starting the Application

When you launch the program, two sample accounts are automatically created:
- **SAV1001** - John Doe (Savings) - $1000 initial balance
- **CHK1002** - Jane Smith (Checking) - $500 initial balance

### Menu Options

```
--- Banking Menu ---
1. Display Account Info      - View account details
2. Deposit Money            - Add funds to account
3. Withdraw Money           - Remove funds from account
4. Transfer Money           - Move funds between accounts
5. Apply Interest           - Add interest to savings
6. View Transaction History - See all transactions
7. List All Accounts        - View all accounts
8. Exit                     - Close application
```

### Example Operations

#### 1️⃣ Display Account Information
```
Choose an option: 1
Enter account number: SAV1001

=== Savings Account Information ===
Account Number: SAV1001
Account Holder: John Doe
Balance: $1000.00
Interest Rate: 3.50%
Minimum Balance: $100.00
```

#### 2️⃣ Make a Deposit
```
Choose an option: 2
Enter account number: CHK1002
Enter amount to deposit: 250
Deposited $250.00. New balance: $750.00
```

#### 3️⃣ Withdraw Money
```
Choose an option: 3
Enter account number: SAV1001
Enter amount to withdraw: 150
Withdrew $150.00. New balance: $850.00
```

#### 4️⃣ Transfer Between Accounts
```
Choose an option: 4
Enter source account: SAV1001
Enter destination account: CHK1002
Enter amount: 300

Processing transfer...
Withdrew $300.00. New balance: $550.00
Deposited $300.00. New balance: $1050.00
Transfer successful!
```

#### 5️⃣ Apply Interest (Savings Only)
```
Choose an option: 5
Enter savings account number: SAV1001
Interest of $19.25 applied at 3.50%. New balance: $569.25
```

#### 6️⃣ View Transaction History
```
Choose an option: 6
Enter account number: SAV1001

=== Transaction History ===
[2025-09-30 14:30:15] OPENING DEPOSIT: $1000.00 | Balance: $1000.00
[2025-09-30 14:32:20] WITHDRAWAL: $150.00 | Balance: $850.00
[2025-09-30 14:35:10] WITHDRAWAL: $300.00 | Balance: $550.00
```

## 📦 Code Structure

### File Organization
```
Bank.java (Single file containing all classes)
│
├── Transaction          (Records transaction details)
├── Account             (Abstract base class)
├── SavingsAccount      (Extends Account)
├── CheckingAccount     (Extends Account)
├── BankSystem          (Manages all accounts)
└── Bank                (Main class with UI)
```

### Class Responsibilities

| Class | Purpose |
|-------|---------|
| **Transaction** | Store transaction metadata (type, amount, timestamp, balance) |
| **Account** | Define common account behavior and structure |
| **SavingsAccount** | Implement savings-specific features (interest, min balance) |
| **CheckingAccount** | Implement checking-specific features (overdraft) |
| **BankSystem** | Central management for all banking operations |
| **Bank** | User interface and program entry point |

## 📚 Class Documentation

### Transaction Class
**Purpose:** Records individual banking transactions

**Key Fields:**
- `type` - Transaction type (DEPOSIT, WITHDRAWAL, etc.)
- `amount` - Transaction amount
- `timestamp` - When transaction occurred
- `balanceAfter` - Account balance after transaction

### Account Class (Abstract)
**Purpose:** Base template for all account types

**Key Methods:**
- `deposit(double amount)` - Add money to account
- `withdraw(double amount)` - Remove money (with validation)
- `displayAccountInfo()` - Abstract method for account details
- `showTransactionHistory()` - Display transaction log

**Key Fields:**
- `accountNumber` - Unique identifier
- `accountHolder` - Owner's name
- `balance` - Current account balance
- `transactionHistory` - List of all transactions

### SavingsAccount Class
**Purpose:** Savings account with interest and minimum balance

**Special Features:**
- Minimum balance requirement: $100
- Interest rate application
- Enhanced withdrawal validation

**Key Methods:**
- `applyInterest()` - Calculate and add interest

### CheckingAccount Class
**Purpose:** Checking account with overdraft protection

**Special Features:**
- Overdraft limit (configurable)
- Overdraft fee: $1.50 per transaction when negative
- No minimum balance

**Key Methods:**
- `withdraw()` - Override with overdraft logic

### BankSystem Class
**Purpose:** Manages all accounts and operations

**Key Methods:**
- `createSavingsAccount()` - Create new savings account
- `createCheckingAccount()` - Create new checking account
- `getAccount()` - Retrieve account by number
- `transfer()` - Transfer funds between accounts
- `listAllAccounts()` - Display all accounts

**Key Fields:**
- `accounts` - HashMap storing all accounts
- `accountCounter` - Auto-increment for account numbers

## 📊 Sample Output

### Complete Session Example
```
===========================================
   WELCOME TO JAVA OOP BANKING SYSTEM
===========================================

Savings account created successfully! Account Number: SAV1001
Checking account created successfully! Account Number: CHK1002

--- Banking Menu ---
1. Display Account Info
2. Deposit Money
3. Withdraw Money
4. Transfer Money
5. Apply Interest (Savings Only)
6. View Transaction History
7. List All Accounts
8. Exit
Choose an option: 7

=== All Bank Accounts ===
SAV1001 - John Doe: $1000.00
CHK1002 - Jane Smith: $500.00

Choose an option: 2
Enter account number: SAV1001
Enter amount to deposit: 500
Deposited $500.00. New balance: $1500.00

Choose an option: 5
Enter savings account number: SAV1001
Interest of $52.50 applied at 3.50%. New balance: $1552.50

Choose an option: 8
Thank you for using our banking system!
```

## 🔒 Validation & Error Handling

### Implemented Validations

1. **Amount Validation**
   - Deposits must be positive
   - Withdrawals must be positive

2. **Balance Validation**
   - Insufficient funds check
   - Minimum balance enforcement (Savings)
   - Overdraft limit check (Checking)

3. **Account Validation**
   - Account existence verification
   - Account type verification (for interest)

### Error Messages
```
"Deposit amount must be positive!"
"Withdrawal amount must be positive!"
"Insufficient funds!"
"Cannot withdraw! Minimum balance of $100.00 must be maintained."
"Exceeds overdraft limit!"
"Invalid account number(s)!"
"Account not found!"
"Not a savings account!"
```

## 🎓 Learning Outcomes

By studying this code, you will understand:

### OOP Principles
- ✅ How to design class hierarchies
- ✅ When to use abstract classes
- ✅ Method overriding and polymorphism
- ✅ Encapsulation best practices

### Java Programming
- ✅ Collections (ArrayList, HashMap)
- ✅ Date and time handling (LocalDateTime)
- ✅ String formatting (printf)
- ✅ Input handling (Scanner)

### Software Design
- ✅ Separation of concerns
- ✅ Single responsibility principle
- ✅ Code organization
- ✅ User interface design

## 🚧 Future Enhancements

### Potential Improvements

**Security Features:**
- [ ] User authentication system
- [ ] PIN/Password protection
- [ ] Session management
- [ ] Transaction authorization

**New Features:**
- [ ] Fixed deposit accounts
- [ ] Loan man