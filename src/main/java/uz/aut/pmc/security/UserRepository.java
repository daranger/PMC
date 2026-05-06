package uz.aut.pmc.security;

import uz.aut.pmc.security.role.*;

import java.util.ArrayList;
import java.util.List;

public class UserRepository {
    private final List<User> users = new ArrayList<>();

    public UserRepository() {
        try {
            byte[] salt1 = PasswordUtils.generateSalt();
            byte[] hash1 = PasswordUtils.hashPassword("1111", salt1);
            users.add(new User("Roman", salt1, hash1, new Commander()));

            byte[] salt2 = PasswordUtils.generateSalt();
            byte[] hash2 = PasswordUtils.hashPassword("2222", salt2);
            users.add(new User("Alisher", salt2, hash2, new Operator()));

            byte[] salt3 = PasswordUtils.generateSalt();
            byte[] hash3 = PasswordUtils.hashPassword("3333", salt2);
            users.add(new User("Leonard", salt3, hash3, new IntelligenceOfficer()));

            byte[] salt4 = PasswordUtils.generateSalt();
            byte[] hash4 = PasswordUtils.hashPassword("4444", salt2);
            users.add(new User("Hondamir", salt4, hash4, new TacticalOfficer()));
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
