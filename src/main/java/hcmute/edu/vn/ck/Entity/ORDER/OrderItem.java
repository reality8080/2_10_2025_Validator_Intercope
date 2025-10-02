package hcmute.edu.vn.ck.Entity.ORDER;

import hcmute.edu.vn.ck.Entity.PRODUCT.Product;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "order_items")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItem {
    @Id
    private String itemId;

    @DBRef
    @NotNull(message = "Order is required")
    private Order order;

    @DBRef
    @NotNull(message = "Product is required")
    private Product product;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    @Min(value = 0, message = "Unit price must be non-negative")
    private double unitPrice;
}
