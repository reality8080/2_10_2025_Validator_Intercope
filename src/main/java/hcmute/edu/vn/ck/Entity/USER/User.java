package hcmute.edu.vn.ck.Entity.USER;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "Users")
public class User {
    @Id
    private String userId;
    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;
    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    private String password;
    @NotNull(message = "Role is required")
    @Pattern(regexp = "CUSTOMER|STAFF|ADMIN", message = "Role must be CUSTOMER, STAFF, or ADMIN")
    private String role; // CUSTOMER, STAFF, ADMIN
    private LocalDateTime createdAt;
}
