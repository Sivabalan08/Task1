package Task1;

import Task1.InsufficientFundsException;

class Account {

    int accountNumber;
    double balance;

    void deposit(double amount) {
        balance += amount;
    }

    void withdraw(double amount) throws InsufficientFundsException {

        if(amount > balance) {
            throw new InsufficientFundsException("Insufficient balance");
        }

        balance -= amount;
    }
}