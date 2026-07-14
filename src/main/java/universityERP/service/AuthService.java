package universityERP.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import universityERP.model.AppUser;
import universityERP.repository.AppUserRepository;

@Service
public class AuthService {
    public static final String SESSION_AUTHENTICATED = "UNI_ERP_AUTHENTICATED";
    public static final String SESSION_USERNAME = "UNI_ERP_USERNAME";
    public static final String SESSION_FULL_NAME = "UNI_ERP_FULL_NAME";

    private final AppUserRepository users;
    private final PasswordEncoder encoder;

    public AuthService(AppUserRepository users, PasswordEncoder encoder) {
        this.users = users;
        this.encoder = encoder;
    }

    public AppUser authenticate(String email, String password) {
        return users.findByEmailIgnoreCase(email.trim())
                .filter(user -> encoder.matches(password, user.getPasswordHash()))
                .orElse(null);
    }

    public AppUser register(String fullName, String email, String password) {
        String normalized = email.trim().toLowerCase();
        if (users.existsByEmailIgnoreCase(normalized)) {
            throw new IllegalArgumentException("An account with this email already exists.");
        }
        AppUser user = new AppUser();
        user.setFullName(fullName.trim());
        user.setEmail(normalized);
        user.setPasswordHash(encoder.encode(password));
        user.setRole("ADMIN");
        return users.save(user);
    }
}
