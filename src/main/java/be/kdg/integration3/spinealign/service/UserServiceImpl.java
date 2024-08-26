package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.repositories.UserRepo;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService{
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public void createAccount(String username, String password) {
        try {
            userRepo.createAccount(username, password);
        } catch (Exception e) {
            throw new IllegalArgumentException("Username already exists");
        }
    }

    @Override
    public void login(String username, String password) {
        try {
            userRepo.login(username, password);
        } catch (Exception e) {
            throw new IllegalArgumentException("Username or password incorrect");
        }
    }
}

