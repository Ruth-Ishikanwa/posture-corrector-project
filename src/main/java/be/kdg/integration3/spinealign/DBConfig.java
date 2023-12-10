package be.kdg.integration3.spinealign;
import be.kdg.integration3.spinealign.repositories.UserJDBCRepo;
import be.kdg.integration3.spinealign.repositories.UserRepo;

import java.util.Scanner;

public class DBConfig {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            UserRepo userRepo = new UserJDBCRepo("jdbc:h2:file:./db/spinealigndb");

            userRepo.createUserTable();
            System.out.println("DB Configuration");
            System.out.println("------------------------------");
            System.out.println("1. Register a user");
            System.out.println("2. View user credentials");
            System.out.println("3. Try a mock-login event");
            System.out.println("4. See a user's role");
            System.out.print("Your option: ");
            int option = scanner.nextInt();

            scanner.nextLine();

            switch (option) {
                case 1:
                    System.out.println("Enter a username: ");
                    String username = scanner.nextLine();
                    System.out.println("Enter a password: ");
                    String password = scanner.nextLine();

                    userRepo.createAccount(username, password);
                    break;

                case 2:
                    System.out.println("For which user would you like to see the credentials: ");
                    String user = scanner.nextLine();

                    userRepo.showUserCredentials(user);
                    break;

                case 3:
                    System.out.println("Enter a username: ");
                    String enteredUsername = scanner.nextLine();
                    System.out.println("Enter a password: ");
                    String enteredPassword = scanner.nextLine();

                    userRepo.login(enteredUsername, enteredPassword);

                    // Run with --scan to see errors in case of wrong credentials

                    break;

                case 4:
                    System.out.println("For which user would you like to see the role: ");
                    String userRole = scanner.nextLine();

                    userRepo.showUserRole(userRole);
                    break;

                default:
                    System.out.println("Error switch case!! >:(");
                    break;
            }

        }
    }
