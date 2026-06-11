package service;
import java.util.List;
import model.*;
import database.*;
public class BankingService {
    private User user;
    private UserRepository userRepository;
    private TransactionRepository transactionRepository;
    public BankingService(User user){
    if(user==null)
        throw new IllegalArgumentException(
                "User cannot be Null..."
        );

    this.user = user;
    this.userRepository = new UserRepository();
    this.transactionRepository = new TransactionRepository();
}
public void deposit(double amount){

    user.getAccount().deposit(amount);

    userRepository.updateBalance(
            user.getAccount().getAccountNumber(),
            user.getAccount().getBalance()
    );
    transactionRepository.saveTransaction(
        user.getAccount().getAccountNumber(),
        "DEPOSIT",
        amount,
        "Amount Deposited"
);
}
public boolean withdraw(double amount){

    boolean success =
            user.getAccount().withdraw(amount);

    if(success){

        userRepository.updateBalance(
                user.getAccount().getAccountNumber(),
                user.getAccount().getBalance()
        );
        transactionRepository.saveTransaction(
        user.getAccount().getAccountNumber(),
        "WITHDRAW",
        amount,
        "Amount Withdrawn"
);
    }

    return success;
}
public double getBalance(){

    return userRepository.getBalance(
            user.getAccount()
                .getAccountNumber()
    );
}
public List<Transaction> getTransactions(){

    return transactionRepository
            .getTransactionHistory(
                    user.getAccount()
                            .getAccountNumber()
            );
}
}
