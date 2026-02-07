package uz.aut.pmc.controller;

import uz.aut.pmc.security.AuthService;
import uz.aut.pmc.security.User;

import java.util.Scanner;

public class AuthController {
    private final AuthService authService = new AuthService();

    public User authenticate() {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter login:");
        String login = sc.nextLine();

        System.out.println("Enter password:");
        String password = sc.nextLine();

        User user = authService.login(login, password);

        System.out.println("Welcome, " + user.getUsername());
        System.out.println("Role: " + user.getRole().getClass().getSimpleName());

        return user;

    }
}
