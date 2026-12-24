
# Class Diagram

```mermaid
classDiagram

class BankOperations {
  <<interface>>
  +deposit(double)
  +withdraw(double)
  +checkBalance()
  +showTransactions()
}

class BankAccount {
  <<abstract>>
  -accountNumber
  -accountHolder
  -balance
  -history
  +getAccountNumber()
  +getAccountHolder()
  +deposit(double)
  +withdraw(double)
  +checkBalance()
  +showTransactions()
}

class SavingsAccount {
  +withdraw(double)
}

class Transaction {
  -type
  -amount
  -date
  +toString()
}

class Main {
  +main(String[] args)
}

BankOperations <|.. BankAccount
BankAccount <|-- SavingsAccount
Main --> BankAccount
BankAccount --> Transaction
```
