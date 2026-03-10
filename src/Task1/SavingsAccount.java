package Task1;

class SavingsAccount extends Account {
    double rate = 0.05;//set rate of intrest as 5%

    void calculateInterest() {
        double interest = balance * rate;
        balance += interest;
    }
}