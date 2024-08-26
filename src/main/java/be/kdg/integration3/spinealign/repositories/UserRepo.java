package be.kdg.integration3.spinealign.repositories;

public interface UserRepo {
    void createUserTable();

    void createAccount(String username, String password);

    void login(String username, String password);

    void showUserCredentials(String username);

    void showUserRole(String username);
}
