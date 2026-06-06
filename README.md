# 💰 Expense Manager

Expense Manager is a JavaFX desktop application designed to help users manage their personal finances efficiently. The application allows users to track expenses, monitor their wallet balance, manage borrow/owe records, set savings goals, and visualize financial data through interactive charts.

## ✨ Features

### 💵 Wallet Management
- Add money to wallet
- Track current balance
- Monitor total savings

### 📝 Expense Tracking
- Record daily expenses
- Categorize expenses (Food, Travel, Recharge, Shopping, Other)
- Select payment methods (Cash, UPI, Card)
- View transaction history

### 🤝 Borrow & Owe Management
- Record money borrowed from others
- Record money owed to others
- Mark payments as completed
- Track pending and completed transactions

### 🎯 Savings Goal Tracking
- Set personal savings goals
- Monitor progress toward financial targets

### 📊 Data Visualization
- Expense Category Pie Chart
- Borrow vs Owe Pie Chart
- Real-time chart updates

### 🔔 Smart Expense Alerts
- Background monitoring of transactions
- Alerts when multiple small expenses exceed a threshold

### 💾 Persistent Storage
- Save expense records to a text file
- Automatically store transaction data

---

## 🛠 Technologies Used

- Java
- JavaFX
- Object-Oriented Programming (OOP)
- Multithreading
- File Handling
- Exception Handling
- Collections Framework (ArrayList, HashMap)

---

## 📚 OOP Concepts Implemented

### Inheritance
- `Transaction` serves as the base class
- `Expense`, `Borrow`, and `Owe` extend `Transaction`

### Encapsulation
- Private data members with getter methods
- Controlled access to transaction information

### Abstraction
- Common transaction properties managed through a parent class

---

## 🧵 Multithreading

The application uses a background thread to continuously monitor spending behavior.

Features:
- Runs independently from the main UI thread
- Checks transactions periodically
- Displays alerts when excessive small expenses are detected
- Uses JavaFX's `Platform.runLater()` for safe UI updates

---

## 📂 File Handling

Expense records are stored in:

```text
expenses.txt