package uz.aut.pmc.security;


public class AuthService {
    private final UserRepository userRepository = new UserRepository();

    public User login(String username, String password) {
        try {
            User user = userRepository.findByUsername(username);
            if (user == null) {
                throw new RuntimeException("User not found");
            }

            boolean passwordsMatch = PasswordUtils.verifyPasswords(
                    password,
                    user.getSalt(),
                    user.getPasswordHash()
            );
            if (!passwordsMatch) {
                throw new RuntimeException("Invalid password");
            }
            return user;
        } catch (Exception e) {
            throw new RuntimeException(e);
        }

    }

}
