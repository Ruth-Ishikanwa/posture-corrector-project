package be.kdg.integration3.spinealign.repositories;

public interface UserRepo {
    public void createUserTable();

    public void createAccount(String username, String password);

    public void login(String username, String password);

    public void showUserCredentials(String username);

    public void showUserRole(String username);
}
