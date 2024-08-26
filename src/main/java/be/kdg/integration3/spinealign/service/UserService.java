package be.kdg.integration3.spinealign.service;

import java.util.List;

public interface UserService {
    void createAccount(String username, String password);
    void login(String username, String password);
}
