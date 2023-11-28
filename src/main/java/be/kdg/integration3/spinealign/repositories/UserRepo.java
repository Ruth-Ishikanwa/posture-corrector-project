package be.kdg.integration3.spinealign.repositories;

import be.kdg.integration3.spinealign.model.usermanagement.User;

public interface UserRepo {
    void createUserTable();
    User createAccount(User user);
}
