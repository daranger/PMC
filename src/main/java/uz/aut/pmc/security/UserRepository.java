package uz.aut.pmc.security;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private final List<User> users = new ArrayList<>();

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
        for (User u : users) {
            if (u.getUsername().equals(username)) {
                return u;
            }
        }
        return null;
    }
}
