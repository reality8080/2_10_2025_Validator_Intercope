package hcmute.edu.vn.ck.Entity.ORDER;

import hcmute.edu.vn.ck.Entity.USER.User;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "orders")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    private String orderId;

    @DBRef
    @NotNull(message = "User is required")
    private User user;

    @Min(value = 0, message = "Total price must be non-negative")
    private double totalPrice;

    private LocalDateTime createdAt;
}
