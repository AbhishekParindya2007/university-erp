package universityERP.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import universityERP.model.AppUser;
import universityERP.repository.AppUserRepository;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner createAdmin(AppUserRepository users, PasswordEncoder encoder,
            @Value("${app.admin.name}") String name,
            @Value("${app.admin.email}") String email,
            @Value("${app.admin.password}") String password) {
        return args -> {
            if (!users.existsByEmailIgnoreCase(email)) {
                AppUser user = new AppUser();
                user.setFullName(name);
                user.setEmail(email.toLowerCase());
                user.setPasswordHash(encoder.encode(password));
                user.setRole("ADMIN");
                users.save(user);
            }
        };
    }
}
