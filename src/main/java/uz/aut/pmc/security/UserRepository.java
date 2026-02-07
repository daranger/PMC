package uz.aut.pmc.security;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private List<User> users = new ArrayList<>();

    public UserRepository() {
        try {
            byte[] salt1 = PasswordUtils.generateSalt();
            byte[] hash1 = PasswordUtils.hashPassword("1111", salt1);
            users.add(new User("commander", salt1, hash1, new CommanderRole()));

            byte[] salt2 = PasswordUtils.generateSalt();
            byte[] hash2 = PasswordUtils.hashPassword("1111", salt2);
            users.add(new User("operator", salt2, hash2, new OperatorRole()));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public User findByUsername(String username) {
        return users.stream().filter(u -> u.getUsername().equals(username)).findFirst().orElse(null);
    }
}
