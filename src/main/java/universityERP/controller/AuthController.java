package universityERP.controller;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import universityERP.dto.LoginRequest;
import universityERP.dto.LoginResponse;
import universityERP.dto.RegisterRequest;
import universityERP.model.AppUser;
import universityERP.service.AuthService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;
    public AuthController(AuthService authService) { this.authService = authService; }

    @PostMapping("/register")
    public ResponseEntity<?> register(@Valid @RequestBody RegisterRequest request) {
        AppUser user = authService.register(request.getFullName(), request.getEmail(), request.getPassword());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                "success", true, "message", "Registration successful.",
                "fullName", user.getFullName(), "email", user.getEmail()));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request, HttpSession session) {
        AppUser user = authService.authenticate(request.getUsername(), request.getPassword());
        if (user == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(LoginResponse.failure("Invalid email or password."));
        }
        session.setAttribute(AuthService.SESSION_AUTHENTICATED, Boolean.TRUE);
        session.setAttribute(AuthService.SESSION_USERNAME, user.getEmail());
        session.setAttribute(AuthService.SESSION_FULL_NAME, user.getFullName());
        return ResponseEntity.ok(LoginResponse.success(user.getFullName()));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(HttpSession session) {
        if (!Boolean.TRUE.equals(session.getAttribute(AuthService.SESSION_AUTHENTICATED))) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("authenticated", false));
        }
        return ResponseEntity.ok(Map.of("authenticated", true,
                "email", String.valueOf(session.getAttribute(AuthService.SESSION_USERNAME)),
                "fullName", String.valueOf(session.getAttribute(AuthService.SESSION_FULL_NAME))));
    }

    @PostMapping("/logout")
    public Map<String, Boolean> logout(HttpSession session) {
        session.invalidate();
        return Map.of("success", true);
    }
}
