package model;
public class Account {
    private  String accountNumber;
    private  String accountType;
    private double balance;
    private boolean active;
    private static final double MIN_BALANCE = 1000.0;
    private static final double FINE = 100.0;
    public Account(String accountNumber, String accountType, double balance){
        if(balance<0)throw new IllegalArgumentException("The balance must be above zero");
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.active = true;
    }
    public String getAccountType(){
        return accountType;
    }
    public boolean isActive(){
        return active;
    }
    public double getBalance(){
        return balance;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public void deposit(double amount){
        if(amount<=0)throw new IllegalArgumentException("The amount must be greater than zero");
        balance+=amount;
    }public boolean withdraw(double amount){
        if(amount<=0 || amount>balance || balance<=MIN_BALANCE)return false;
        balance-=amount;
        if(balance<MIN_BALANCE){
            balance-=FINE;
        }
        return true;
    }public boolean transferOut(double amount, String receiverAccountNumber) {
        if (amount <= 0 || amount > balance || balance <= MIN_BALANCE)return false;
        balance -= amount;
        return true;
    }public boolean transferIn(double amount, String senderAccountNumber) {
        balance += amount;
        return true;
    }
}
