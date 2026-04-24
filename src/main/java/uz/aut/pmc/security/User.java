package uz.aut.pmc.security;

import uz.aut.pmc.security.ability.MissionCommand;
import uz.aut.pmc.security.role.Role;

public class User {
    private String username;
    private byte[] salt;
    private byte[] passwordHash;
    private Role role;

    public User(String username, byte[] salt, byte[] passwordHash, Role role) {
        this.username = username;
        this.salt = salt;
        this.passwordHash = passwordHash;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public byte[] getSalt() {
        return salt;
    }

    public byte[] getPasswordHash() {
        return passwordHash;
    }

    public Role getRole() {
        return role;
    }
}
