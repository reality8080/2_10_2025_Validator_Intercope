package hcmute.edu.vn.ck.Entity.ORDER;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.util.List;

@Document(collection = "order_item_customizations")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderItemCustomization {
    @Id
    private String customizationId;
    @DBRef
    private OrderItem item;
    private String size; // e.g., "M"
    @Field("toppings")
    private List<String> toppings;
}
