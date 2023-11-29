package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.repositories.UserRepo;
import org.springframework.stereotype.Component;

@Component
public class UserServiceImpl implements UserService{
    private final UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    @Override
    public void createAccount(String username, String password) {
        userRepo.createAccount(username, password);
    }

    @Override
    public void updateAccount(String username, String password) {
        userRepo.updateAccount(username, password);
    }
}
