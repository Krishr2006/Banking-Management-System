package service;

import model.User;
import database.UserRepository;

public class Authentication {

    private UserRepository userRepository;

    public Authentication() {
        this.userRepository = new UserRepository();
    }

    public User authenticate(
            String userId,
            String pin
    ) {

        if (userId == null || pin == null) {
            return null;
        }

        return userRepository.authenticateUser(
                userId,
                pin
        );
    }
}