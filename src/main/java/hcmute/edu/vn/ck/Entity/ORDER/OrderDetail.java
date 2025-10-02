package hcmute.edu.vn.ck.Entity.ORDER;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "order_details")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderDetail {
    @Id
    private String detailId;

    @DBRef
    @NotBlank(message = "Order is required")
    private Order order;

    @NotBlank(message = "Status is required")
    @Pattern(regexp = "PENDING|PREPARING|DELIVERED", message = "Status must be PENDING, PREPARING, or DELIVERED")
    private String status;

    @NotBlank(message = "Payment method is required")
    @Pattern(regexp = "CASH|ONLINE", message = "Payment method must be CASH or ONLINE")
    private String paymentMethod;

    @NotBlank(message = "Delivery address is required")
    @Size(max = 200, message = "Delivery address must not exceed 200 characters")
    private String deliveryAddress;
}
