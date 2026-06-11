import java.util.Scanner;
import model.*;
import service.*;
import database.*;
public class Main {
    public static void main(String[] args) {
        MongoConnection.getDatabase();
        Scanner s = new Scanner(System.in);
        TransferService transfer = new TransferService();
        Authentication authentication = new Authentication();
        UserRegistrationService register = new UserRegistrationService();
        UserRepository userRepository = new UserRepository();
        int choice;
        do
        {
            System.out.println("---------Bank System---------");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter Choice: ");
            choice = s.nextInt();
            s.nextLine();
            switch (choice) 
            {
                case 1:
                    System.out.println("<<<User Register Selected>>>");
                    String userId;
                    do{
                        System.out.print("Enter User ID: ");
                        userId = s.nextLine();
                        if(userRepository.userIdExists(userId)){
                            System.out.println(
                                "❌ User ID already exists. Try another."
                            );
                        }
                    }while(userRepository.userIdExists(userId));
                    System.out.print("Enter Phone Number: ");
                    String phone = s.nextLine();
                    System.out.print("Enter Email: ");
                    String email = s.nextLine();

                    System.out.print("Enter Account Type: ");
                    String accountType = s.nextLine();

                    System.out.print("Enter Initial Deposit Amount: ");
                    double balance = s.nextDouble();
                    s.nextLine();
                    try{
                        User newUser = register.registerUser(userId,phone,email,accountType,balance);
                        System.out.println("✅ Registration successful!");
                        System.out.println("Your Account Number: " +newUser.getAccount().getAccountNumber());
                        System.out.println("Your 6-Digit Pin Number: "+newUser.getPin());
                    }catch (IllegalArgumentException e) {
                        System.out.println("❌ Registration failed: " + e.getMessage());
                    }
                break;
            case 2:
                System.out.println("<<<USER LOGIN>>>");
                System.out.print("Enter User ID: ");
                    String loginUserId = s.nextLine();

                    System.out.print("Enter PIN: ");
                    String loginPin = s.nextLine();

                    User loggedInUser = authentication.authenticate(loginUserId, loginPin);
                    if (loggedInUser == null) {
                        System.out.println("Invalid User ID or PIN");
                        break;
                    }
                    System.out.println("✅ Login successful!");
                    System.out.println("Welcome, " + loggedInUser.getUserId());
                    BankingService bankingservice = new BankingService(loggedInUser);
                    int bankChoice;
                    do {
                        System.out.println("\n===== ATM MENU =====");
                        System.out.println("1. Check Balance");
                        System.out.println("2. Deposit");
                        System.out.println("3. Withdraw");
                        System.out.println("4. View Transactions");
                        System.out.println("5. Transfer Money");
                        System.out.println("6. View Account Details");
                        System.out.println("7. Logout");
                        System.out.print("Enter choice: ");
                        bankChoice = s.nextInt();
                        s.nextLine();
                        switch (bankChoice) {
                            case 1:
                                System.out.println("Current Balance: ₹" + bankingservice.getBalance());
                                break;
                            case 2:
                                System.out.print("Enter deposit amount: ");
                                double depositAmount = s.nextDouble();
                                s.nextLine();
                                bankingservice.deposit(depositAmount);
                                System.out.println("Deposit successful!");
                                break;
                            case 3:
                                System.out.print("Enter withdrawal amount: ");
                                double withdrawAmount = s.nextDouble();
                                s.nextLine();
                                boolean success = bankingservice.withdraw(withdrawAmount);
                                if (success) {
                                    System.out.println("Withdrawal successful!");
                                } else {
                                    System.out.println("Withdrawal failed.");
                                }
                                break;
                            case 4:
                                System.out.println("----- Transaction History -----");
                                for (Transaction t : bankingservice.getTransactions()) {
                                    System.out.println(t);
                                }
                                break;
                            case 5:
                                System.out.println("-----  Money Transaction -----");
                                System.out.print("Enter receiver account number: ");
                                String receiverAcc = s.nextLine();
                                System.out.print("Enter transfer amount: ");
                                double transferAmount = s.nextDouble();
                                s.nextLine();
                                transfer.transfer(loggedInUser,receiverAcc,transferAmount);
                                break;
                            case 6:
                                User details =
                                        userRepository.findByUserId(
                                                loggedInUser.getUserId()
                                        );

                                System.out.println(
                                        "\n===== ACCOUNT DETAILS ====="
                                );

                                System.out.println(
                                        "User ID       : "
                                        + details.getUserId()
                                );

                                System.out.println(
                                        "Phone Number  : "
                                        + details.getPhone()
                                );

                                System.out.println(
                                        "Email         : "
                                        + details.getEmail()
                                );

                                System.out.println(
                                        "Account Number: "
                                        + details.getAccount()
                                                .getAccountNumber()
                                );
                                System.out.println(
                                        "Account Type  : "
                                        + details.getAccount()
                                                .getAccountType()
                                );
                                System.out.println(
                                        "Balance       : ₹"
                                        + String.format(
                                                "%,.2f",
                                                details.getAccount()
                                                    .getBalance()
                                        )
                                );

                                break;
                            case 7:
                                System.out.println("Logging out...");
                                break;
                            default:
                                System.out.println("Invalid option.");
                        }
                    } while (bankChoice != 7);
                break;
            case 3:
                System.out.println("<<<Exiting System>>>");
                break;
                default:
                    System.out.println("<<<Invalid Option is Selected>>>");
                    break;
            }
        }while (choice!=3);

        s.close();
    }
}
