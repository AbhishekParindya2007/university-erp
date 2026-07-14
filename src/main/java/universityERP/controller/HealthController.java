package universityERP.controller;

import java.time.Instant;
import java.util.Map;
import javax.sql.DataSource;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HealthController {
    private final DataSource dataSource;
    public HealthController(DataSource dataSource) { this.dataSource = dataSource; }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        try (var connection = dataSource.getConnection()) {
            return ResponseEntity.ok(Map.of(
                    "status", "UP", "database", connection.isValid(3) ? "CONNECTED" : "UNAVAILABLE",
                    "timestamp", Instant.now().toString()));
        } catch (Exception ex) {
            return ResponseEntity.internalServerError().body(Map.of(
                    "status", "DOWN", "database", "DISCONNECTED", "message", ex.getMessage(),
                    "timestamp", Instant.now().toString()));
        }
    }
}
