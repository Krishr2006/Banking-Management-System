package service;
import java.util.Random;
import database.UserRepository;

import model.*;
public class UserRegistrationService {
    private UserRepository userRepository;
    public UserRegistrationService(){

    this.userRepository =
            new UserRepository();
}
    public  User registerUser(String userId,String phone, String email,String accountType,double balance){
        String accountNumber = generateAccountNumber();
        if(userRepository.userIdExists(userId))
            {
                throw new IllegalArgumentException("User ID already exists");
            }
        Account account = new Account(accountNumber, accountType, balance);
        String pin = generateUniquePin();
        User user = new User(
        userId,
        pin,
        phone,
        email,
        account
);

userRepository.saveUser(
        user.getUserId(),
        user.getPin(),
        phone,
        email,
        accountNumber,
        accountType,
        balance
);
        return user;
    }
    private String generateUniquePin() {
        Random random = new Random();
        String pin;
        boolean exists;

        do {
            pin = String.valueOf(100000 + random.nextInt(900000));
            final String generatedPin =pin;
            exists =userRepository.pinExists(generatedPin);

        } while (exists);

        return pin;
    }
    public static String generateAccountNumber(){
        return "ACC"+System.currentTimeMillis();
    } 
}
