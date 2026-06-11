package service;

import model.User;
import database.*;

public class TransferService {

    private UserRepository userRepository;
    private TransactionRepository transactionRepository;

    public TransferService() {
        this.userRepository = new UserRepository();
        this.transactionRepository = new TransactionRepository();
    }

    public boolean transfer(
            User sender,
            String receiverAccountNumber,
            double amount
    ) {

        if (amount <= 0) {
            System.out.println(
                    "Invalid transfer amount."
            );
            return false;
        }

        User receiver =
                userRepository.findByAccountNumber(
                        receiverAccountNumber
                );

        if (receiver == null) {
            System.out.println(
                    "Receiver account not found."
            );
            return false;
        }

        if (receiver.getAccount()
                .getAccountNumber()
                .equals(
                        sender.getAccount()
                                .getAccountNumber()
                )) {

            System.out.println(
                    "Cannot transfer to your own account."
            );

            return false;
        }

        boolean success =
                userRepository.withdrawFromAccount(
                        sender.getAccount()
                                .getAccountNumber(),
                        amount
                );

        if (!success) {

            System.out.println(
                    "Transfer failed. Insufficient balance."
            );

            return false;
        }

        userRepository.depositToAccount(
                receiverAccountNumber,
                amount
        );
        transactionRepository.saveTransaction(
        sender.getAccount()
                .getAccountNumber(),
        "TRANSFER SENT",
        amount,
        "To " + receiverAccountNumber
);

transactionRepository.saveTransaction(
        receiverAccountNumber,
        "TRANSFER RECEIVED",
        amount,
        "From " +
        sender.getAccount()
                .getAccountNumber()
);

        System.out.println(
                "From: Account Number: "
                        + sender.getAccount()
                                .getAccountNumber()
        );

        System.out.println(
                "TO: Account Number: "
                        + receiverAccountNumber
        );

        System.out.println(
                "Amount: $" + amount
        );

        System.out.println(
                "Transferred successfully!"
        );

        return true;
    }
}