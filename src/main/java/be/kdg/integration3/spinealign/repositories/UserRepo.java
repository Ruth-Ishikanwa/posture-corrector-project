package be.kdg.integration3.spinealign.repositories;

public interface UserRepo {
    public void createUserTable();
    public void createAccount(String username, String password);

    public void updateAccount(String username, String password);
}
