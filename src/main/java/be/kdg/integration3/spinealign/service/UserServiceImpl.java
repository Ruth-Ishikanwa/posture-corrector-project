package be.kdg.integration3.spinealign.service;

import be.kdg.integration3.spinealign.model.usermanagement.User;
import be.kdg.integration3.spinealign.repositories.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements UserService {
    private UserRepo userRepo;

    public UserServiceImpl(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public User createAccount(User user) {
        return userRepo.createAccount(user);
    }

    @Override
    public void updateAccount(String username, String password) {
        userRepo.updateAccount(username, password);
    }
}
