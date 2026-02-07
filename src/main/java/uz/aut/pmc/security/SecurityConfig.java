package uz.aut.pmc.security;

public class SecurityConfig {

    public static String getPepper() {
        String pepper = System.getenv("PMC_PEPPER");

        if (pepper == null) {
            throw new RuntimeException("PMC_PEPPER is not set in environment variables");
        }

        return pepper;
    }
}
